package com.example.payment_service.client;

import com.example.payment_service.dto.PolicyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="policy-service", url="http://localhost:8082")
public interface PolicyClient {

    @GetMapping("/api/v1/policies/{policyNumber}")
    PolicyResponse getPolicy(@PathVariable String policyNumber);
}