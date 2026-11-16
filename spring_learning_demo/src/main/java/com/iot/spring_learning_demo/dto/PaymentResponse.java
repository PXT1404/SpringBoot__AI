package com.iot.spring_learning_demo.dto;

public record PaymentResponse(
        Long orderId,
        String paymentMethod,
        String status,
        String message
) {
}
