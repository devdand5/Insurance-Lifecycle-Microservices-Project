package com.example.policy_service.service;

import org.springframework.stereotype.Service;

@Service
public class PolicyDocumentService {

    public String generateDocument(String policyNumber) {
        return "/docs/" + policyNumber + ".pdf";
    }
}
