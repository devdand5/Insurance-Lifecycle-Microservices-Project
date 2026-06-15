package com.example.underwriting_service.client;

import com.example.underwriting_service.dto.QuoteResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "quotes-service", url = "http://localhost:8085")
public interface QuotesClient {

    @GetMapping("/api/v1/quotes/{quoteId}")
    QuoteResponse getQuote(@PathVariable String quoteId);

    @PutMapping("/api/v1/quotes/{quoteId}/status")
    void updateQuoteStatus(@PathVariable String quoteId,
                           @RequestParam("status") String status);
}