package com.example.claims_service.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "claims")
public class Claim {

    @Id
    private String id;

    private String policyNumber;

    private double claimAmount;

    private String claimReason;

    private ClaimStatus status;

    private LocalDateTime createdAt;
}
