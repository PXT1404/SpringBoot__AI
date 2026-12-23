package com.example.productservice.mapper;

import com.example.productservice.domain.OrderItem;
import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.repository.OrderItemRepository;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper {
    public OrderItem toOrderItem (CreateOrderItemRequest request){
        return new OrderItem(
                null,
                request.orderId(),
                request.productId(),
                null,
                null,
                null,
                null,
                null
        );
    }

    public OrderItemResponse toResponse (OrderItem orderItem){
        return new OrderItemResponse(
                orderItem.orderId(),
                orderItem.productId(),
                orderItem.unitPrice(),
                orderItem.quantity(),
                orderItem.subtotal()
        );
    }
}
