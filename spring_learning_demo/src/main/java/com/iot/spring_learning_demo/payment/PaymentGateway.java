package com.iot.spring_learning_demo.payment;

import com.iot.spring_learning_demo.dto.PaymentRequest;
import com.iot.spring_learning_demo.dto.PaymentResponse;

public interface PaymentGateway {
    PaymentResponse payment(PaymentRequest request);
}


