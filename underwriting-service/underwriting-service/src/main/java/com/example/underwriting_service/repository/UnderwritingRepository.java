package com.example.underwriting_service.repository;

import com.example.underwriting_service.model.Underwriting;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UnderwritingRepository
        extends MongoRepository<Underwriting, String> {

    Optional<Underwriting> findByQuoteId(String quoteId);
}