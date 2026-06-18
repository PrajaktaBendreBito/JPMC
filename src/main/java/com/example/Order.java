package com.example.order.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Represents a customer order containing one or more items.
 */
public class Order {

    private String id;
    private String customerId;
    private List<OrderItem> items;
    private double totalAmount;
    private OrderStatus status;
    private String shippingAddress;
    private String trackingNumber;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String notes;

    public Order() {
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.CREATED;
    }

    public Order(String id, String customerId, List<OrderItem> items) {
        this.id = id;
        this.customerId = customerId;
        this.items = items;
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.CREATED;
    }

    // No validation in setters — CRA should flag
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public List<OrderItem> getItems() { return items; } // Returning mutable internal list
    public void setItems(List<OrderItem> items) { this.items = items; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; } // Allows negative

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public double calculateSubtotal() {
        if (items == null) return 0;
        double subtotal = 0;
        for (OrderItem item : items) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        return subtotal;
    }

    // Using double for money — floating point precision issues
    public double calculateTax(double taxRate) {
        return calculateSubtotal() * taxRate;
    }

    public double calculateTotal(double taxRate) {
        return calculateSubtotal() + calculateTax(taxRate);
    }

    // equals/hashCode only on id — potential issue if id is null
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Order)) return false;
        Order other = (Order) obj;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        // Leaking customer ID and full address in toString
        return "Order{id='" + id + "', customerId='" + customerId +
               "', total=" + totalAmount + ", status=" + status +
               ", address='" + shippingAddress + "'}";
    }
}
