package com.example.productservice.mapper;

import com.example.productservice.dto.request.CreateOrderRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.model.Order;
import com.example.productservice.model.OrderStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderMapper {
    private final OrderItemMapper orderItemMapper;

    public OrderMapper(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }
    public Order toOrder (CreateOrderRequest request){
        return new Order(
                null,
                request.userId(),
                List.of(),
                BigDecimal.ZERO,
                OrderStatus.PENDING,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    public OrderResponse toResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(orderItemMapper::toResponse) // đổi tên method cho khớp OrderItemMapper của bạn
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                itemResponses,
                order.getSubtotal(),
                order.getStatus()
        );
    }
}
