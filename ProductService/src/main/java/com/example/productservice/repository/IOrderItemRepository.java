package com.example.productservice.repository;

import com.example.productservice.model.OrderItem;

import java.math.BigDecimal;

public interface IOrderItemRepository {
    OrderItem save (OrderItem orderItem, BigDecimal price, BigDecimal subtotal);
}
