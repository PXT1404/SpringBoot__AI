package com.example.productservice.dto.request;

import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record UpdateOrderRequest(
        Long userId,
        List<OrderItem> orderItems,
        Long shippingAddressId,
        String promotionCode,
        OrderStatus status,
        BigDecimal subtotal,
        BigDecimal discountAmount,
        BigDecimal total
) {}
