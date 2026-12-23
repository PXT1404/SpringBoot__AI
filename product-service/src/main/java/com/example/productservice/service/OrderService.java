package com.example.productservice.service;

import com.example.productservice.dto.request.CreateOrderRequest;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.mapper.OrderMapper;
import com.example.productservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    private final OrderItemService orderItemService;


    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper, OrderItemService orderItemService) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderItemService = orderItemService;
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

        orderRepository.

        for (int i =0; i < request.items().size(); i++){
            orderItemService.create()
        }
    }
}
