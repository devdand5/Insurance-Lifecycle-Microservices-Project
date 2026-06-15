package com.example.policy_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PolicyRequest {

    @NotBlank
    private String quoteId;
}