package com.iot.beanlifecycle.dto;

public record CartRequest(
        Long userId,
        Long productId,
        Integer quantity
) {
}
