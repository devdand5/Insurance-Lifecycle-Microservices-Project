package com.example.underwriting_service.model;

import com.example.underwriting_service.model.UnderwritingStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "underwriting")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Underwriting {

    @Id
    private String underwritingId;

    @Indexed(unique = true)   // ⭐ IMPORTANT
    private String quoteId;
    private int claimCount;
    private double noClaimBonus;
    private UnderwritingStatus status;
    private String remarks;
}