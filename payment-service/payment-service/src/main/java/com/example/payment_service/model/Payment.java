package com.example.payment_service.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "payments")
public class Payment {

    @Id
    private String id;
    @Indexed(unique = true)
    private String policyNumber;
    private double amount;
    private String paymentMethod;
    private PaymentStatus status;
    private LocalDateTime createdAt;
}
