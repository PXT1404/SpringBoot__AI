package com.example.productservice.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderItem(
        Long id,
        Long orderId,
        Long productId,
        BigDecimal unitPrice,
        Integer quantity,
        BigDecimal subtotal,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
