package com.example.productservice.dto.request;

import java.math.BigDecimal;

// PATCH: các trường null được hiểu là không cập nhật
public record PatchProductRequest(
        String name,
        BigDecimal price,
        Integer quantity
) {
}