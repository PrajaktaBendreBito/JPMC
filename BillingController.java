package com.example.billing.controller;

import com.example.billing.dto.BillingRequest;
import com.example.billing.entity.Invoice;
import com.example.billing.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping("/generate")
    public Invoice generateInvoice(
            @RequestBody BillingRequest request) {

        return billingService.generateInvoice(request);
    }
}