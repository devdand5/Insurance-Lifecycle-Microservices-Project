package com.example.claims_service.dto;

import com.example.claims_service.model.ClaimStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ClaimResponse {
    private String claimId;
    private String policyNumber;
    private double claimAmount;
    private String claimReason;
    private ClaimStatus status;
    private LocalDateTime createdAt;
}
