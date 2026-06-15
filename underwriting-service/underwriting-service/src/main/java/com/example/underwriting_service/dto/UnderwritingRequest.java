package com.example.underwriting_service.dto;

import lombok.Data;

@Data
public class UnderwritingRequest {
    private String quoteId;
    private int claimCount;
    private double noClaimBonus;
}
