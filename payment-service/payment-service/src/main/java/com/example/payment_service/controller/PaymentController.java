package com.example.payment_service.controller;

import com.example.payment_service.dto.PaymentRequest;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.model.PaymentStatus;
import com.example.payment_service.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/test")
    public String test() {
        return "Payment service working";
    }

    @PostMapping("/initiate")
    public PaymentResponse initiatePayment(@RequestBody PaymentRequest request) {
        return paymentService.initiatePayment(request);
    }

    @PostMapping("/{paymentId}/status")
    public ResponseEntity<String> updatePaymentStatus(
            @PathVariable String paymentId,
            @RequestParam PaymentStatus status
    ) {
        paymentService.updatePaymentStatus(paymentId, status);

        String message;

        if (status == PaymentStatus.SUCCESS) {
            message = "Payment successful. status updated to: " + status;
        } else if (status == PaymentStatus.FAILED) {
            message = "Payment failed. status updated to: " + status;
        } else {
            message = "Payment status updated to: " + status;
        }

        return ResponseEntity.ok(message);
    }
}