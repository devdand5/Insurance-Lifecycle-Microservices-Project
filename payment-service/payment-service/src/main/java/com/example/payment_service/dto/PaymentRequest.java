package com.example.payment_service.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String policyNumber;
    private double amount;
    private String paymentMethod;
}
