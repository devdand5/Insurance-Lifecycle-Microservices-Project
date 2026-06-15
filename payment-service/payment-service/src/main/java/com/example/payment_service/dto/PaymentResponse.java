package com.example.payment_service.dto;

import com.example.payment_service.model.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {
    private String paymentId;
    private String paymentLink;
    private PaymentStatus status;
}
