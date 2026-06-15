package com.example.claims_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "payment-topic", groupId = "insurance-group")
    public void consume(String message) {
        System.out.println("Received Kafka Message: " + message);
    }
}