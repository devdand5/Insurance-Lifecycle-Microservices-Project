package com.example.claims_service.service;

import com.example.claims_service.dto.ClaimRequest;
import com.example.claims_service.dto.ClaimResponse;
import com.example.claims_service.model.Claim;
import com.example.claims_service.model.ClaimStatus;
import com.example.claims_service.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;

    public ClaimService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    // 1️⃣ Register a new claim
    public ClaimResponse registerClaim(ClaimRequest request) {

        Claim claim = new Claim();
        claim.setPolicyNumber(request.getPolicyNumber());
        claim.setClaimAmount(request.getClaimAmount());
        claim.setClaimReason(request.getClaimReason());
        claim.setStatus(ClaimStatus.SUBMITTED);
        claim.setCreatedAt(LocalDateTime.now());

        Claim savedClaim = claimRepository.save(claim);
        return mapToResponse(savedClaim);
    }

    // 2️⃣ Get all claims by policy number
    // Throws 404 if no claims exist for given policy number
    public List<ClaimResponse> getClaimsByPolicyNumber(String policyNumber) {

        List<Claim> claims = claimRepository.findByPolicyNumber(policyNumber);

        if (claims.isEmpty()) {
            throw new RuntimeException(
                    "No claims found for policy number: " + policyNumber
            );
        }

        return claims.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 3️⃣ Get claim by claimId
    // Throws 404 if claimId does not exist
    public ClaimResponse getClaimById(String claimId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() ->
                        new RuntimeException("Claim not found with id: " + claimId));

        return mapToResponse(claim);
    }

    // 🔁 Helper method: Entity → DTO
    private ClaimResponse mapToResponse(Claim claim) {
        return new ClaimResponse(
                claim.getId(),
                claim.getPolicyNumber(),
                claim.getClaimAmount(),
                claim.getClaimReason(),
                claim.getStatus(),
                claim.getCreatedAt()
        );
    }
}
