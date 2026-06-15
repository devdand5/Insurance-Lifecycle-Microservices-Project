package com.example.claims_service.dto;

import lombok.Data;

@Data
public class ClaimRequest {
    private String policyNumber;
    private double claimAmount;
    private String claimReason;
}
