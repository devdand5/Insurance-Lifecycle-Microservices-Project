package com.example.quotes_service.dto;

import lombok.Data;

@Data
public class QuoteRequest {

    private String vehicleType;
    private int vehicleAge;
    private int customerAge;
    private String customerName;
    private String city;
    private double baseValue;
}