package com.example.policy_service.client;

import com.example.policy_service.dto.UnderwritingResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "underwriting-service", url = "http://localhost:8081")
public interface UnderwritingClient {

    @GetMapping("/api/v1/underwriting/{quoteId}/decision")
    UnderwritingResponse getDecision(@PathVariable("quoteId") String quoteId);
}