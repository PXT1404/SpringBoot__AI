package com.example.productservice.mapper;

import com.example.productservice.domain.Order;
import com.example.productservice.domain.OrderStatus;
import com.example.productservice.dto.request.UpdateOrderRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.dto.response.ProductResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderMapper {
//    public Order toOrder (Long id, UpdateOrderRequest request){
//        return new Order(
//                id,
//                request.userId(),
//                request.orderItems(),
//                request.shippingAddressId(),
//                request.promotionCode(),
//                request.status(),
//                request.subtotal(),
//                request.discountAmount(),
//                request.total(),
//                LocalDateTime.now(),
//                LocalDateTime.now()
//        );
//    }

    public OrderResponse toResponse (Order order){
        return new OrderResponse(
                order.id(),
                order.userId(),
                order.orderItems(),
                order.shippingAddressId(),
                order.promotionCode(),
                order.status(),
                order.total(),
                order.createdAt()
        );
    }


    public OrderResponse toUpdateResponse(Order savedOrder, List<OrderItemResponse> savedItems, BigDecimal subtotal) {
        return new OrderResponse(
                savedOrder.id(),
                savedOrder.userId(),
                savedItems,
                savedOrder.shippingAddressId(),
                savedOrder.promotionCode(),
                OrderStatus.CONFIRMED,
                subtotal,
                savedOrder.createdAt()
        );
    }
}
