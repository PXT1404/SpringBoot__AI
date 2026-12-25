package com.example.productservice.controller;

import com.example.productservice.ApiResponse;
import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.request.CreateOrderRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.service.OrderItemService;
import com.example.productservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> create (
            @Valid @RequestBody CreateOrderRequest request){
        OrderResponse response = orderService.create(request);
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Order created successfully",
                        response
                )
        );
    }
}
