package com.iot.spring_learning_demo.dto;

public record PaymentRequest (
    Long orderId,
    double amount,
    String paymentMethod
){}
