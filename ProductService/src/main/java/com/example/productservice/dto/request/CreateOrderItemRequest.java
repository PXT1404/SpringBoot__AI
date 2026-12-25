package com.example.productservice.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateOrderItemRequest(
        @NotNull(message = "ProductId is required")
        @Positive(message = "ProductId must be greater than 0")
        Long productId,

        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be greater than 0")
        @Max(value = 1000, message = "Quantity cannot exceed 1000")
        Integer quantity
) {
}
