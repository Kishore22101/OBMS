package com.obms.service;

import com.obms.model.PaymentMethod;

public interface PaymentGateway {
    PaymentResult charge(String username, double amount, PaymentMethod method, String paymentToken);
}
