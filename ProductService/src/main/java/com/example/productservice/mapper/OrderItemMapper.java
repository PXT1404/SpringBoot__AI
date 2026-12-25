package com.example.productservice.mapper;

import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.model.OrderItem;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class OrderItemMapper {
    public OrderItem toOrderItem (CreateOrderItemRequest request, Long orderId){
        return new OrderItem(
                null,
                orderId,
                request.productId(),
                request.quantity(),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    public OrderItemResponse toResponse (OrderItem orderItem){
        return new OrderItemResponse(
                orderItem.id(),
                orderItem.orderId(),
                orderItem.productId(),
                orderItem.quantity(),
                orderItem.unitPrice(),
                orderItem.subtotal()
        );
    }

    public OrderItem toOrderItem(OrderItemResponse response){
        LocalDateTime now = LocalDateTime.now();
        return  new OrderItem(
                response.id(),
                response.orderId(),
                response.productId(),
                response.quantity(),
                response.unitPrice(),
                response.subtotal(),
                now,
                now
        );
    }

}
