package com.example.productservice.repository;

import com.example.productservice.domain.OrderItem;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository {
    OrderItem save (OrderItem orderItem);
}
