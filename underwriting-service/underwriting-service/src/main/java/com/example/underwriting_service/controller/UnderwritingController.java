package com.example.underwriting_service.controller;

import com.example.underwriting_service.dto.UnderwritingRequest;
import com.example.underwriting_service.dto.UnderwritingResponse;
import com.example.underwriting_service.service.UnderwritingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/underwriting")
@RequiredArgsConstructor
public class UnderwritingController {

    private final UnderwritingService underwritingService;

    @PostMapping("/review")
    public UnderwritingResponse review(@RequestBody UnderwritingRequest request) {
        return underwritingService.review(request);
    }

    @GetMapping("/{quoteId}/decision")
    public UnderwritingResponse getDecision(@PathVariable String quoteId) {
        return underwritingService.getDecision(quoteId);
    }
}
