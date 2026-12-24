package com.example.productservice.dto.request;

import com.example.productservice.domain.OrderStatus;
import com.example.productservice.validation.annotation.ValidPromotionCode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CreateOrderRequest(

        @NotEmpty(message = "Order must contain at least one item")
        List<@Valid CreateOrderItemRequest> items,

        @NotNull(message = "Shipping address is required")
        @Positive(message = "Shipping address ID must be positive")
        Long shippingAddressId,

        @Size(max = 50,
                message = "Promotion code cannot exceed 50 characters")
        @ValidPromotionCode
        String promotionCode

) {}
