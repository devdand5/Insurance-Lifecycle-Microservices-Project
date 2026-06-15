package com.example.policy_service.dto;

import lombok.Data;

@Data
public class QuoteDto {

    private String quoteId;
    private String vehicleType;
    private Double premiumAmount;
    private String status;
}