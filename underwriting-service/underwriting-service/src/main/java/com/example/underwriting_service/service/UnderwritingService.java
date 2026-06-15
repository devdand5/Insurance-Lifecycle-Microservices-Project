package com.example.underwriting_service.service;

import com.example.underwriting_service.client.QuotesClient;
import com.example.underwriting_service.dto.QuoteResponse;
import com.example.underwriting_service.dto.UnderwritingRequest;
import com.example.underwriting_service.dto.UnderwritingResponse;
import com.example.underwriting_service.model.Underwriting;
import com.example.underwriting_service.model.UnderwritingStatus;
import com.example.underwriting_service.repository.UnderwritingRepository;
import lombok.RequiredArgsConstructor;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UnderwritingService {

    private final KieContainer kieContainer;
    private final UnderwritingRepository repository;
    private final QuotesClient quotesClient;

    public UnderwritingResponse review(UnderwritingRequest request) {

        // 🔹 Step 1: Get Quote from Quotes Service
        QuoteResponse quote = quotesClient.getQuote(request.getQuoteId());

        // 🔹 Step 2: Create or Fetch Underwriting entity (FIX for duplicate key)
        Underwriting underwriting = repository.findByQuoteId(request.getQuoteId())
                .orElse(
                        Underwriting.builder()
                                .quoteId(request.getQuoteId())
                                .build()
                );

        // update fields
        underwriting.setClaimCount(request.getClaimCount());
        underwriting.setNoClaimBonus(request.getNoClaimBonus());

        // 🔹 Step 3: Apply Drools Rules
        KieSession kieSession = kieContainer.newKieSession("ksession-rules");

        try {
            kieSession.insert(underwriting);
            kieSession.insert(quote);
            kieSession.fireAllRules();
        } finally {
            kieSession.dispose();
        }

        // 🔹 Step 4: If rules did not set status, apply default logic
        if (underwriting.getStatus() == null) {
            if (request.getClaimCount() > 3 || quote.getRiskScore() > 70) {
                underwriting.setStatus(UnderwritingStatus.REJECTED);
                underwriting.setRemarks("High risk profile");
            } else {
                underwriting.setStatus(UnderwritingStatus.APPROVED);
                underwriting.setRemarks("Eligible for policy");
            }
        }

        // 🔹 Step 5: Save Underwriting Decision
        repository.save(underwriting);

        // 🔹 Step 6: Update Quote Status via Feign
        quotesClient.updateQuoteStatus(
                underwriting.getQuoteId(),
                underwriting.getStatus().name()
        );

        // 🔹 Step 7: Return Response
        return UnderwritingResponse.builder()
                .underwritingId(underwriting.getUnderwritingId())
                .quoteId(underwriting.getQuoteId())
                .decision(underwriting.getStatus().name())
                .remarks(underwriting.getRemarks())
                .build();
    }

    public UnderwritingResponse getDecision(String quoteId) {

        Underwriting underwriting = repository.findByQuoteId(quoteId)
                .orElseThrow(() -> new RuntimeException("Decision not found"));

        return UnderwritingResponse.builder()
                .underwritingId(underwriting.getUnderwritingId())
                .quoteId(underwriting.getQuoteId())
                .decision(underwriting.getStatus().name())
                .remarks(underwriting.getRemarks())
                .build();
    }
}