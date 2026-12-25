package com.example.productservice.dto.response;

import com.example.productservice.model.OrderItem;
import com.example.productservice.model.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
    Long id,
    Long userId,
    List<OrderItemResponse> items,
    BigDecimal subtotal,
    OrderStatus status

){}
