package com.example.quotes_service.dto;

import com.example.quotes_service.model.QuoteStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuoteResponse {

    private String quoteId;
    private double premium;
    private int riskScore;
    private QuoteStatus status;
}