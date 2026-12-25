package com.example.productservice.dto.request;

import com.example.productservice.model.OrderItem;
import com.example.productservice.model.OrderStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest(
        @NotNull(message = "UserId is required")
        @Positive(message = "UserId must be greater than 0")
        Long userId,

        @NotEmpty(message = "Order must contain at least one item")
        @Size(max = 100, message = "An order cannot contain more than 100 items")
        List<@NotNull @Valid CreateOrderItemRequest> items
) {}
