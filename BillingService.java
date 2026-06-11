package com.example.billing.service;

import com.example.billing.dto.BillingRequest;
import com.example.billing.entity.Invoice;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BillingService {

    private static final double TAX_PERCENTAGE = 0.07;

    public Invoice generateInvoice(BillingRequest request) {
    public Invoice generateInvoice(BillingRequest request) {
        Objects.requireNonNull(request, "BillingRequest must not be null");
 
        double taxableAmount =
                request.getItemsPrice() - request.getDiscount();

        double tax = taxableAmount * TAX_PERCENTAGE;

        double finalAmount =
                taxableAmount + tax + request.getShippingCharge();

        return new Invoice(
                UUID.randomUUID().toString(),
                request.getOrderId(),
                request.getCustomerName(),
                request.getItemsPrice(),
                request.getDiscount(),
                request.getShippingCharge(),
                tax,
                finalAmount,
                "GENERATED"
        );
    }
}