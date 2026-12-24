package com.example.productservice.service;

import com.example.productservice.domain.Order;
import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.OrderStatus;
import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.request.CreateOrderRequest;
import com.example.productservice.dto.request.UpdateOrderRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.exception.OrderNotFoundException;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.OrderItemMapper;
import com.example.productservice.mapper.OrderMapper;
import com.example.productservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    private final OrderItemService orderItemService;
    private final OrderItemMapper orderItemMapper;


    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper, OrderItemService orderItemService, OrderItemMapper orderItemMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderItemService = orderItemService;
        this.orderItemMapper = orderItemMapper;
    }

    public OrderResponse create (CreateOrderRequest request){
        if(request == null ){
            throw new IllegalArgumentException("Chua co thong tin dat hang");
        }

        if(request.items() == null){
            throw new IllegalArgumentException("Chua co thong tin san pham");
        }
        if(request.shippingAddressId() == null) {
            throw new IllegalArgumentException("Chua co thong tin dia chi giao hang");
        }
        if (request.items().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        Order order = new Order(
                null,
                1L,
                List.of(),
                request.shippingAddressId(),
                request.promotionCode(),
                OrderStatus.PENDING,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                LocalDateTime.now(),
                LocalDateTime.now()

        );

        List<OrderItemResponse> savedItems = new ArrayList<>();
        Order savedOrder = orderRepository.save(order);
        BigDecimal subtotal = BigDecimal.ZERO;

        for (CreateOrderItemRequest itemRequest : request.items()){
            CreateOrderItemRequest orderItemRequest = new CreateOrderItemRequest(
                    savedOrder.id(),
                    itemRequest.productId(),
                    itemRequest.quantity()
            );

            OrderItemResponse orderItemResponse = orderItemService.create(orderItemRequest);

            if (orderItemResponse != null){
                subtotal.add(orderItemResponse.subtotal());
                savedItems.add(orderItemResponse);
            }
        }

        return orderMapper.toUpdateResponse(savedOrder, savedItems, subtotal);
    }

//    public OrderResponse update (Long id, UpdateOrderRequest request){
//        getOrderOrThrow(id);
//
//        Order updateOrder = orderMapper.toOrder(id, request);
//
//        Order savedOrder = orderRepository.save(updateOrder);
//
//        return orderMapper.toResponse(savedOrder);
//
//    }

    private Order getOrderOrThrow (Long id){
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(
                        "Order " + id  + " not found"
                ));
    }
}
