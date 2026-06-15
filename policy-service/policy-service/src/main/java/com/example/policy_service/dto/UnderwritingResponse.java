package com.example.policy_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnderwritingResponse {

    private String quoteId;
    private String decision;    // 👈 STRING, not enum
    private String remarks;
}
//public class UnderwritingResponse {
//
//    private String underwritingId;
//    private String quoteId;
//    private String decision;
//    private String remarks;
//}