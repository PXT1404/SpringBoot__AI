package com.example.productservice.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

// Dữ liệu Client gửi lên để tạo sản phẩm
public record CreateProductRequest(

        @NotBlank(message = "Product name is required")
        @Size(min = 3, max = 100,
                message = "Product name must be between 3 and 100 characters")
        String name,

        @Size(max = 500,
                message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull(message = "Quantity is required")
        @PositiveOrZero(message = "Quantity must be >= 0")
        Integer quantity,

        @NotBlank(message = "Category is required")
        @Size(max = 100, message = "Category cannot exceed 100 characters")
        String category

) {}
