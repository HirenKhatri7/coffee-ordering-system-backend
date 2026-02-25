package com.example.OrderService.External;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentClientFallback implements PaymentClient {

    @Override
    public ResponseEntity<String> initiatePayment(Long orderId, Double amount) {
        throw new RuntimeException("Payment Service is currently unavailable. Please try again later.");
    }
}
