package com.example.payment_service.service;

import com.example.payment_service.client.PolicyClient;
import com.example.payment_service.dto.PaymentRequest;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.dto.PolicyResponse;
import com.example.payment_service.model.Payment;
import com.example.payment_service.model.PaymentStatus;
import com.example.payment_service.repository.PaymentRepository;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PolicyClient policyClient;
    private final KafkaProducerService kafkaProducerService;

    public PaymentService(PaymentRepository paymentRepository, PolicyClient policyClient, KafkaProducerService kafkaProducerService) {
        this.paymentRepository = paymentRepository;
        this.policyClient = policyClient;
        this.kafkaProducerService = kafkaProducerService;
    }

    public PaymentResponse initiatePayment(PaymentRequest request) {

        PolicyResponse policy;

        try {
            policy = policyClient.getPolicy(request.getPolicyNumber());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Policy not found: " + request.getPolicyNumber()
            );
        } catch (FeignException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Policy Service is currently unavailable"
            );
        }

        Payment payment = new Payment();
        payment.setPolicyNumber(request.getPolicyNumber());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());

        Payment saved = paymentRepository.save(payment);

        String mockPaymentLink = "https://mock-razorpay/pay/" + saved.getId();

        return new PaymentResponse(
                saved.getId(),
                mockPaymentLink,
                saved.getStatus()
        );
    }

    public void updatePaymentStatus(String paymentId, PaymentStatus status) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));

        payment.setStatus(status);
        paymentRepository.save(payment);
        if (status == PaymentStatus.SUCCESS) {
            kafkaProducerService.sendPaymentSuccessEvent(paymentId);
        }
    }
}