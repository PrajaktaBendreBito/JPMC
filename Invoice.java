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
    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getItemsPrice() {
        return itemsPrice;
    }

    public void setItemsPrice(double itemsPrice) {
        this.itemsPrice = itemsPrice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getShippingCharge() {
        return shippingCharge;
    }

    public void setShippingCharge(double shippingCharge) {
        this.shippingCharge = shippingCharge;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}