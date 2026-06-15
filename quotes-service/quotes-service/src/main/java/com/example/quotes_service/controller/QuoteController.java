package com.example.quotes_service.controller;

import com.example.quotes_service.dto.QuoteRequest;
import com.example.quotes_service.dto.QuoteResponse;
import com.example.quotes_service.model.Quote;
import com.example.quotes_service.model.QuoteStatus;
import com.example.quotes_service.service.QuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping("/motor")
    public QuoteResponse createQuote(@RequestBody QuoteRequest request) {
        return quoteService.calculateQuote(request);
    }

    // ✅ FIXED METHOD
    @GetMapping("/{quoteId}")
    public ResponseEntity<Quote> getQuote(@PathVariable String quoteId) {

        try {
            Quote quote = quoteService.getQuote(quoteId);
            return ResponseEntity.ok(quote);

        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{quoteId}/status")
    public Quote updateQuoteStatus(
            @PathVariable String quoteId,
            @RequestParam QuoteStatus status) {

        return quoteService.updateQuoteStatus(quoteId, status);
    }
}