package com.example.claims_service.controller;

import com.example.claims_service.dto.ClaimRequest;
import com.example.claims_service.dto.ClaimResponse;
import com.example.claims_service.service.ClaimService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/register")
    public ClaimResponse registerClaim(@RequestBody ClaimRequest request) {
        return claimService.registerClaim(request);
    }

    @GetMapping("/policy/{policyNo}")
    public List<ClaimResponse> getClaimsByPolicy(@PathVariable String policyNo) {
        return claimService.getClaimsByPolicyNumber(policyNo);
    }
}
