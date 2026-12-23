package com.example.productservice.dto.request;

public record CreateOrderItemRequest(
        Long orderId,
        Long productId,
        Integer quantity
) {}
