package com.iot.spring_learning_demo.service;

import com.iot.spring_learning_demo.dto.PaymentRequest;
import com.iot.spring_learning_demo.dto.PaymentResponse;
import com.iot.spring_learning_demo.exception.ProductNotFoundException;
import com.iot.spring_learning_demo.payment.PaymentGateway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Map;

@Service
public class PaymentService {
    private final Map<String, PaymentGateway> paymentGateways;

    public PaymentService(Map<String, PaymentGateway> paymentGateways) {
        this.paymentGateways = paymentGateways;
    }

    public PaymentResponse processPayment (PaymentRequest paymentRequest){
        String paymentMethod = paymentRequest.paymentMethod()
                .trim()
                .toLowerCase(Locale.ROOT);

        PaymentGateway paymentGateway = paymentGateways.get(paymentMethod);

        if (paymentGateway == null) throw new ProductNotFoundException( "Unsupported payment method: "
                + paymentRequest.paymentMethod());

        return paymentGateway.payment(paymentRequest);
    }
}
