package com.example.productservice.dto.request;

import com.example.productservice.domain.OrderStatus;

import java.util.List;

public record CreateOrderRequest(
        List<CreateOrderItemRequest> items,
        Long shippingAddressId,
        String promotionCode
) {
}
