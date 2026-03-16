package com.obms.service;

import com.obms.model.PaymentMethod;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class MockPaymentGateway implements PaymentGateway {

    @Override
    public PaymentResult charge(String username, double amount, PaymentMethod method, String paymentToken) {
        if (paymentToken == null || paymentToken.isBlank()) {
            return new PaymentResult(false, null, "Payment token is required");
        }

        String tx = method.name() + "-" + username + "-" + Instant.now().toEpochMilli();
        return new PaymentResult(true, tx, "Payment captured successfully");
    }
}
