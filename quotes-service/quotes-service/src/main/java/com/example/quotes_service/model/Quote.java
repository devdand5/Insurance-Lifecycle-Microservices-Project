package com.example.quotes_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "quotes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quote {

    @Id
    private String quoteId;

    private String vehicleType;
    private int vehicleAge;
    private int customerAge;
    private String customerName;
    private String city;

    private double baseValue;
    private double premium;
    private int riskScore;
    private QuoteStatus status;

}