package com.example.productservice.dto.request;

import java.math.BigDecimal;

// PATCH: các trường null được hiểu là không cập nhật
public record ProductPatchRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stock
) {
}