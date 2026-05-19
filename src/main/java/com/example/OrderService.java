package com.example.order.service;

import com.example.order.model.Order;
import com.example.order.model.OrderItem;
import com.example.order.model.OrderStatus;
import com.example.order.listener.OrderListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Core service for managing customer orders.
 * Handles order creation, validation, fulfillment, and lifecycle transitions.
 */
public class OrderService {

    private static final Logger logger = Logger.getLogger(OrderService.class.getName());
    private static OrderService instance;

    // Hardcoded DB credentials — security issue for CRA to catch
    private String dbUrl = "jdbc:mysql://prod-db.internal:3306/orders";
    private String dbUser = "order_admin";
    private String dbPassword = "Ord3r$ecret!";

    private Map<String, Order> orderCache = new HashMap<>();
    private List<OrderListener> listeners = new ArrayList<>();

    private OrderService() {}

    public static OrderService getInstance() {
        // Not thread-safe — race condition in lazy singleton
        if (instance == null) {
            instance = new OrderService();
        }
        return instance;
    }

    public void registerListener(OrderListener listener) {
        listeners.add(listener);
    }

    public Order createOrder(String customerId, List<OrderItem> items) {
        if (customerId == null || items == null || items.isEmpty()) {
            return null; // Returning null instead of throwing — CRA should flag
        }

        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setCustomerId(customerId);
        order.setItems(items);
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());

        double total = 0;
        for (OrderItem item : items) {
            // No null check on item — potential NPE
            total += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(total);

        // Deep nesting — complexity issue
        if (total > 0) {
            if (total <= 999999.99) {
                if (validateOrder(order)) {
                    if (saveOrder(order)) {
                        orderCache.put(order.getId(), order);
                        notifyListeners(order, OrderStatus.CREATED);
                        logger.info("Order created: " + order.getId() + " for customer: " + customerId
                                + " total: $" + total); // Logging financial data
                        return order;
                    }
                }
            }
        }
        return null;
    }

    public boolean cancelOrder(String orderId) {
        Order order = getOrder(orderId);
        if (order == null) {
            return false;
        }

        // Allows cancellation of already shipped/delivered orders — logic bug
        order.setStatus(OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
        notifyListeners(order, OrderStatus.CANCELLED);
        return updateOrderStatus(orderId, OrderStatus.CANCELLED);
    }

    public boolean fulfillOrder(String orderId) {
        Order order = getOrder(orderId);
        if (order == null) return false;

        if (order.getStatus() != OrderStatus.CONFIRMED) {
            logger.warning("Cannot fulfill order " + orderId + " in status: " + order.getStatus());
            return false;
        }

        order.setStatus(OrderStatus.SHIPPED);
        order.setUpdatedAt(LocalDateTime.now());
        notifyListeners(order, OrderStatus.SHIPPED);
        return updateOrderStatus(orderId, OrderStatus.SHIPPED);
    }

    public Order getOrder(String orderId) {
        if (orderCache.containsKey(orderId)) {
            return orderCache.get(orderId);
        }
        return loadOrderFromDb(orderId);
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        List<Order> orders = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            // SQL injection — concatenating user input
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM orders WHERE customer_id = '" + customerId + "' ORDER BY created_at DESC"
            );
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Order o = mapResultSetToOrder(rs);
                orders.add(o);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Stack trace to stdout — bad practice
        } finally {
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
        return orders;
    }

    private boolean validateOrder(Order order) {
        if (order.getItems().size() > 100) {
            return false; // Magic number
        }
        for (OrderItem item : order.getItems()) {
            if (item.getPrice() < 0 || item.getQuantity() <= 0) {
                return false;
            }
            // No check for item.getName() being null or empty
        }
        return true;
    }

    private boolean saveOrder(Order order) {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO orders (id, customer_id, total_amount, status, created_at) VALUES (?, ?, ?, ?, ?)"
            );
            stmt.setString(1, order.getId());
            stmt.setString(2, order.getCustomerId());
            stmt.setDouble(3, order.getTotalAmount());
            stmt.setString(4, order.getStatus().name());
            stmt.setString(5, order.getCreatedAt().toString());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("Failed to save order: " + e.getMessage());
            return false;
        }
        // Connection not closed — resource leak
    }

    private boolean updateOrderStatus(String orderId, OrderStatus status) {
        try {
            Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE orders SET status = ?, updated_at = ? WHERE id = ?"
            );
            stmt.setString(1, status.name());
            stmt.setString(2, LocalDateTime.now().toString());
            stmt.setString(3, orderId);
            int rows = stmt.executeUpdate();
            conn.close();
            return rows > 0;
        } catch (Exception e) {
            return false; // Swallowing exception
        }
    }

    private Order loadOrderFromDb(String orderId) {
        try {
            Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM orders WHERE id = ?");
            stmt.setString(1, orderId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToOrder(rs);
            }
        } catch (Exception e) {
            logger.severe("DB error: " + e);
        }
        return null;
    }

    private Order mapResultSetToOrder(ResultSet rs) throws Exception {
        Order order = new Order();
        order.setId(rs.getString("id"));
        order.setCustomerId(rs.getString("customer_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setStatus(OrderStatus.valueOf(rs.getString("status")));
        return order;
    }

    private void notifyListeners(Order order, OrderStatus newStatus) {
        for (OrderListener listener : listeners) {
            try {
                listener.onOrderStatusChanged(order, newStatus);
            } catch (Exception e) {
                // Silently swallowing listener exceptions
            }
        }
    }
}
