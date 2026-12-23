package com.example.productservice.dto.response;

import java.math.BigDecimal;

public record OrderItemResponse(
        Long orderId,
        Long productId,
        BigDecimal unitPrice,
        Integer quantity,
        BigDecimal subtotal
) {}
