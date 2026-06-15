package com.example.policy_service.client;

import com.example.policy_service.dto.QuoteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "quotes-service", url = "http://localhost:8085")
public interface QuotesClient {

    @GetMapping("/api/v1/quotes/{quoteId}")
    QuoteDto getQuote(@PathVariable("quoteId") String quoteId);
}