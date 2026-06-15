package com.example.payment_service.repository;

import com.example.payment_service.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

public interface PaymentRepository extends MongoRepository<Payment, String> {
}
