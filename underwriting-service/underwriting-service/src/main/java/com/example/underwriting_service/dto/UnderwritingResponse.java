package com.example.underwriting_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnderwritingResponse {

    private String underwritingId;
    private String quoteId;
    private String decision;
    private String remarks;
}