package com.example.quotes_service.service;

import com.example.quotes_service.dto.QuoteRequest;
import com.example.quotes_service.dto.QuoteResponse;
import com.example.quotes_service.model.Quote;
import com.example.quotes_service.model.QuoteStatus;
import com.example.quotes_service.repository.QuoteRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class QuoteService {

    private final QuoteRepository quoteRepository;

    public QuoteService(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    public QuoteResponse calculateQuote(QuoteRequest request) {

        double basePremium = request.getBaseValue() * 0.02;
        int riskScore = 50;

        if (request.getCustomerAge() < 25) {
            basePremium *= 1.10;
            riskScore += 10;
        }

        if (request.getVehicleAge() > 5) {
            basePremium *= 1.15;
            riskScore += 15;
        }

        if ("Mumbai".equalsIgnoreCase(request.getCity())
                || "Delhi".equalsIgnoreCase(request.getCity())) {
            basePremium *= 1.05;
            riskScore += 5;
        }

        Quote quote = Quote.builder()
                .quoteId(UUID.randomUUID().toString())
                .vehicleType(request.getVehicleType())
                .vehicleAge(request.getVehicleAge())
                .customerAge(request.getCustomerAge())
                .customerName(request.getCustomerName())
                .city(request.getCity())
                .baseValue(request.getBaseValue())
                .premium(basePremium)
                .riskScore(riskScore)
                .status(QuoteStatus.CREATED)
                .build();

        Quote savedQuote = quoteRepository.save(quote);

        return QuoteResponse.builder()
                .quoteId(savedQuote.getQuoteId())
                .premium(savedQuote.getPremium())
                .riskScore(savedQuote.getRiskScore())
                .status(savedQuote.getStatus())
                .build();
    }

    public Quote getQuote(String quoteId) {
        return quoteRepository.findById(quoteId)
                .orElseThrow(() -> new RuntimeException("Quote not found"));
    }
    public Quote updateQuoteStatus(String quoteId, QuoteStatus status) {

        Quote quote = quoteRepository.findById(quoteId)
                .orElseThrow(() -> new RuntimeException("Quote not found"));

        quote.setStatus(status);
        return quoteRepository.save(quote);
    }
}