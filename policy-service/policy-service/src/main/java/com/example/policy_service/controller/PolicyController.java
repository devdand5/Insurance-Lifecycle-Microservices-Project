package com.example.policy_service.controller;

import com.example.policy_service.dto.PolicyRequest;
import com.example.policy_service.dto.PolicyResponse;
import com.example.policy_service.service.PolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;

    @PostMapping("/issue")
    public PolicyResponse issuePolicy(@RequestBody PolicyRequest request) {
        return policyService.issuePolicy(request);
    }

    @GetMapping("/health")
    public String health() {
        return "Policy Service OK";
    }

    @GetMapping("/{policyNumber}")
    public PolicyResponse getPolicy(@PathVariable String policyNumber) {
        return policyService.getPolicy(policyNumber);
    }
}
