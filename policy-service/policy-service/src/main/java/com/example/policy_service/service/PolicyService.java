package com.example.policy_service.service;

import com.example.policy_service.client.QuotesClient;
import com.example.policy_service.client.UnderwritingClient;
import com.example.policy_service.dto.PolicyRequest;
import com.example.policy_service.dto.PolicyResponse;
import com.example.policy_service.dto.QuoteDto;
import com.example.policy_service.dto.UnderwritingResponse;
import com.example.policy_service.model.Policy;
import com.example.policy_service.model.PolicyStatus;
import com.example.policy_service.repository.PolicyRepository;
import com.example.policy_service.util.SnowflakeIdGenerator;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final SnowflakeIdGenerator idGenerator;
    private final PolicyDocumentService documentService;
    private final UnderwritingClient underwritingClient;
    private final QuotesClient quotesClient;

    public PolicyResponse issuePolicy(PolicyRequest request) {

        QuoteDto quote;

        // 1️⃣ Fetch Quote Details
        try {
            quote = quotesClient.getQuote(request.getQuoteId());
        } catch (FeignException.NotFound ex) {
            return new PolicyResponse(
                    null,
                    "FAILED",
                    null,
                    "Invalid Quote ID"
            );
        }

        if (quote == null) {
            return new PolicyResponse(
                    null,
                    "FAILED",
                    null,
                    "Invalid Quote ID"
            );
        }

        // 2️⃣ Fetch Underwriting Decision
        UnderwritingResponse uwResponse;

        try {
            uwResponse = underwritingClient.getDecision(request.getQuoteId());
        } catch (FeignException.NotFound ex) {
            return new PolicyResponse(
                    null,
                    "FAILED",
                    null,
                    "Underwriting decision not found. Please review quote first."
            );
        }

        // 3️⃣ Check Decision
        if (uwResponse.getDecision() == null ||
                !"APPROVED".equalsIgnoreCase(uwResponse.getDecision())) {

            return new PolicyResponse(
                    null,
                    "REJECTED",
                    null,
                    "Policy Rejected"
            );
        }

        // 4️⃣ Create Policy
        Policy policy = new Policy();
        policy.setPolicyNumber("POL-" + idGenerator.nextId());
        policy.setQuoteId(quote.getQuoteId());
        policy.setVehicleType(quote.getVehicleType());
        policy.setPremiumAmount(quote.getPremiumAmount());
        policy.setStatus(PolicyStatus.ACTIVE);
        policy.setStartDate(LocalDate.now());
        policy.setEndDate(LocalDate.now().plusYears(1));

        String documentPath =
                documentService.generateDocument(policy.getPolicyNumber());
        policy.setDocumentPath(documentPath);

        policyRepository.save(policy);

        return new PolicyResponse(
                policy.getPolicyNumber(),
                policy.getStatus().name(),
                policy.getDocumentPath(),
                "Policy Issued Successfully"
        );
    }

    public PolicyResponse getPolicy(String policyNumber) {

        Policy policy = policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        return new PolicyResponse(
                policy.getPolicyNumber(),
                policy.getStatus().name(),
                policy.getDocumentPath(),
                null
        );
    }
}