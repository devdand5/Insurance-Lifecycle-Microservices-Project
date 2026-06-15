package com.example.claims_service.repository;

import com.example.claims_service.model.Claim;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ClaimRepository extends MongoRepository<Claim, String> {

    List<Claim> findByPolicyNumber(String policyNumber);
}
