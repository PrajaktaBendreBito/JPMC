package com.example.billing.entity;

public class Invoice {

    private String invoiceId;
    private String orderId;
    private String customerName;
    private double itemsPrice;
    private double discount;
    private double shippingCharge;
    private double tax;
    private double finalAmount;
    private String status;

    public Invoice() {
    }

    public Invoice(String invoiceId,
                   String orderId,
                   String customerName,
                   double itemsPrice,
                   double discount,
                   double shippingCharge,
                   double tax,
                   double finalAmount,
                   String status) {
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.customerName = customerName;
        this.itemsPrice = itemsPrice;
        this.discount = discount;
        this.shippingCharge = shippingCharge;
        this.tax = tax;
        this.finalAmount = finalAmount;
        this.status = status;
    }

    // Getters and Setters
}