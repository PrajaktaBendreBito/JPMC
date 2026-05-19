package com.example.order.model;

/**
 * Represents a single item within an order.
 */
public class OrderItem {

    private String productId;
    private String name;
    private double price;
    private int quantity;
    private String sku;
    private double weight;
    private String category;

    public OrderItem() {}

    public OrderItem(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // No validation — allows negative price
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // No validation — allows zero or negative quantity
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getLineTotal() {
        return price * quantity; // No overflow check
    }

    // Using double for money calculations — precision issue
    public double getDiscountedTotal(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            return getLineTotal(); // Silently ignoring invalid discount
        }
        return getLineTotal() * (1 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return "OrderItem{productId='" + productId + "', name='" + name +
               "', price=" + price + ", qty=" + quantity + "}";
    }
}
