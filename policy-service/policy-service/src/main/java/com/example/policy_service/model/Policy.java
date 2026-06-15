package com.example.policy_service.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@RequiredArgsConstructor
@Document(collection = "policies")
public class Policy {

    @Id
    private String id;

    @Indexed(unique = true)   // ⭐ IMPORTANT
    private String policyNumber;
    private String quoteId;

    private String customerName;
    private String vehicleType;

    private Double premiumAmount;

    private PolicyStatus status;

    private LocalDate startDate;
    private LocalDate endDate;

    private String documentPath;
}
