package com.example.order.listener;

import com.example.order.model.Order;
import com.example.order.model.OrderStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Listener interface and default implementation for order lifecycle events.
 * Handles notifications, audit logging, and inventory updates on status changes.
 */
public class OrderListener {

    private static final Logger logger = Logger.getLogger(OrderListener.class.getName());

    // Hardcoded notification endpoint — should be configurable
    private static final String NOTIFICATION_API = "http://internal-notify.svc:8080/api/send";
    private static final String AUDIT_DB_URL = "jdbc:mysql://audit-db.internal:3306/audit_log";

    private List<String> auditLog = new ArrayList<>(); // Unbounded in-memory list — memory leak risk

    /**
     * Called when an order's status changes.
     * Orchestrates notification, audit, and inventory side effects.
     */
    public void onOrderStatusChanged(Order order, OrderStatus newStatus) {
        if (order == null || newStatus == null) {
            return; // Silently ignoring null args
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String logEntry = String.format("[%s] Order %s -> %s (customer: %s, total: $%.2f)",
                timestamp, order.getId(), newStatus.getDisplayName(),
                order.getCustomerId(), order.getTotalAmount());

        logger.info(logEntry);
        auditLog.add(logEntry);

        // Nested conditionals — high cyclomatic complexity
        if (newStatus == OrderStatus.CONFIRMED) {
            sendNotification(order, "Your order " + order.getId() + " has been confirmed!");
            reserveInventory(order);
        } else if (newStatus == OrderStatus.SHIPPED) {
            sendNotification(order, "Your order " + order.getId() + " has been shipped! "
                    + "Tracking: " + order.getTrackingNumber());
            updateInventory(order, "SHIPPED");
        } else if (newStatus == OrderStatus.DELIVERED) {
            sendNotification(order, "Your order " + order.getId() + " has been delivered.");
            updateInventory(order, "DELIVERED");
        } else if (newStatus == OrderStatus.CANCELLED) {
            sendNotification(order, "Your order " + order.getId() + " has been cancelled.");
            releaseInventory(order);
            // Should also trigger refund processing — missing logic
        } else if (newStatus == OrderStatus.REFUNDED) {
            sendNotification(order, "Refund processed for order " + order.getId());
            releaseInventory(order);
        } else if (newStatus == OrderStatus.FAILED) {
            sendNotification(order, "There was an issue with your order " + order.getId()
                    + ". Please contact support.");
            releaseInventory(order);
        }
    }

    private void sendNotification(Order order, String message) {
        // TODO: implement actual HTTP call to NOTIFICATION_API
        // Currently just logging — no real notification sent
        System.out.println("NOTIFY [" + order.getCustomerId() + "]: " + message);
    }

    private void reserveInventory(Order order) {
        if (order.getItems() == null) return;
        for (int i = 0; i < order.getItems().size(); i++) {
            // Simulating inventory reservation
            logger.info("Reserved inventory for product: "
                    + order.getItems().get(i).getProductId()
                    + " qty: " + order.getItems().get(i).getQuantity());
        }
        // No error handling if reservation fails — could lead to overselling
    }

    private void updateInventory(Order order, String action) {
        if (order.getItems() == null) return;
        for (int i = 0; i < order.getItems().size(); i++) {
            logger.info("Inventory " + action + " for product: "
                    + order.getItems().get(i).getProductId());
        }
    }

    private void releaseInventory(Order order) {
        if (order.getItems() == null) return;
        for (int i = 0; i < order.getItems().size(); i++) {
            logger.info("Released inventory for product: "
                    + order.getItems().get(i).getProductId()
                    + " qty: " + order.getItems().get(i).getQuantity());
        }
    }

    public List<String> getAuditLog() {
        return auditLog; // Returning mutable internal list — encapsulation break
    }

    public void clearAuditLog() {
        auditLog.clear();
    }

    public int getAuditLogSize() {
        return auditLog.size();
    }
}
