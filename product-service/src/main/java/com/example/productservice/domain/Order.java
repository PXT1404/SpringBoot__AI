package com.example.productservice.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record Order(
        Long id,
        Long userId,
        List<OrderItem> orderItems,
        Long shippingAddressId,
        String promotionCode,
        OrderStatus status,
        BigDecimal subtotal,
        BigDecimal discountAmount,
        BigDecimal total,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
