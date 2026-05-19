package com.example.model;

import java.time.LocalDateTime;

/**
 * Represents a financial transaction in the payment system.
 */
public class Transaction {

    private String id;
    private double amount;
    private String cardNumber;
    private String encryptedCardNumber;
    private String customerId;
    private String status;
    private String countryCode;
    private String currency;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Transaction() {
        this.createdAt = LocalDateTime.now();
        this.status = "CREATED";
    }

    public Transaction(String id, double amount, String cardNumber, String customerId) {
        this.id = id;
        this.amount = amount;
        this.cardNumber = cardNumber;
        this.customerId = customerId;
        this.createdAt = LocalDateTime.now();
        this.status = "CREATED";
    }

    // No validation in setters — CRA should flag this
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; } // Allows negative amounts

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getEncryptedCardNumber() { return encryptedCardNumber; }
    public void setEncryptedCardNumber(String encryptedCardNumber) {
        this.encryptedCardNumber = encryptedCardNumber;
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // equals/hashCode only on id — potential issue if id is null
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (!(obj instanceof Transaction)) return false;
        Transaction other = (Transaction) obj;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Transaction{id='" + id + "', amount=" + amount +
               ", customerId='" + customerId + "', status='" + status +
               "', card='" + cardNumber + "'}"; // Leaking card number in toString
    }
}
