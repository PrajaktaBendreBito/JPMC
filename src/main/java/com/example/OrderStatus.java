package com.example.order.model;

/**
 * Enum representing the lifecycle states of an order.
 * Defines valid transitions and display metadata.
 */
public enum OrderStatus {

    CREATED("Created", "Order has been placed", false),
    CONFIRMED("Confirmed", "Payment verified and order confirmed", false),
    PROCESSING("Processing", "Order is being prepared", false),
    SHIPPED("Shipped", "Order has been dispatched", false),
    DELIVERED("Delivered", "Order has been delivered", true),
    CANCELLED("Cancelled", "Order was cancelled", true),
    REFUNDED("Refunded", "Payment has been refunded", true),
    FAILED("Failed", "Order processing failed", true);

    private final String displayName;
    private final String description;
    private final boolean terminal;

    OrderStatus(String displayName, String description, boolean terminal) {
        this.displayName = displayName;
        this.description = description;
        this.terminal = terminal;
    }

    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
    public boolean isTerminal() { return terminal; }

    /**
     * Checks if a transition from this status to the target is valid.
     * Missing several valid transitions — incomplete state machine.
     */
    public boolean canTransitionTo(OrderStatus target) {
        if (this.terminal) {
            return false; // Terminal states can't transition
        }

        // Incomplete switch — missing cases for PROCESSING
        switch (this) {
            case CREATED:
                return target == CONFIRMED || target == CANCELLED;
            case CONFIRMED:
                return target == PROCESSING || target == CANCELLED;
            case PROCESSING:
                return target == SHIPPED || target == FAILED;
            case SHIPPED:
                return target == DELIVERED;
            default:
                return false;
        }
        // Missing: SHIPPED -> CANCELLED (return/refund scenario)
        // Missing: DELIVERED -> REFUNDED
        // Missing: CONFIRMED -> REFUNDED
    }

    /**
     * Returns the next expected status in the happy path.
     * Does not account for error/exception flows.
     */
    public OrderStatus nextStatus() {
        switch (this) {
            case CREATED: return CONFIRMED;
            case CONFIRMED: return PROCESSING;
            case PROCESSING: return SHIPPED;
            case SHIPPED: return DELIVERED;
            default: return this; // Returns self for terminal — could be confusing
        }
    }

    public static OrderStatus fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            return CREATED; // Defaulting to CREATED on bad input — questionable
        }
        try {
            return OrderStatus.valueOf(value.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            return CREATED; // Silently defaulting instead of throwing
        }
    }
}
