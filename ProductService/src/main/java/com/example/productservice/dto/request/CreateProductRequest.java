package com.example.productservice.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank (message = "Product name is required")
        @Size(min = 5, max = 100,
                message = "Product name must be between 3 and 100 characters")
        String name,

        @Size(max = 50,
                message = "Product description must be than 100 characters")
        String description,

        @NotNull
        @DecimalMin(value = "0.01",
                message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull
        @PositiveOrZero(message = "Quantity must be >= 0")
        Integer quantity,

        @NotBlank (message = "Product category is required")
        String category
) {
}
