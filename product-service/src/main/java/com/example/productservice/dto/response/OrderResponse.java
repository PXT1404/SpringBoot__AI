package com.example.productservice.dto.response;

import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.OrderStatus;
import com.example.productservice.dto.request.CreateOrderItemRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        Long userId,
        List<OrderItemResponse> orderItems,
        Long shippingAddressId,
        String promotuionCode,
        OrderStatus status,
        BigDecimal total,
        LocalDateTime createdAt
) {
}
