package com.example.underwriting_service.dto;

import lombok.Data;

@Data
public class QuoteResponse {

    private String quoteId;
    private double premium;
    private int riskScore;
    private String status;

}