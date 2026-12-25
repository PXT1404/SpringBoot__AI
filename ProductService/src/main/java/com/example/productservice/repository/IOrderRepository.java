package com.example.productservice.repository;

import com.example.productservice.model.Order;

import java.util.Optional;

public interface IOrderRepository {
    Order save (Order order);

    Optional<Order> findById (Long id);
}
