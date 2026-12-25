package com.example.productservice.controller;

import com.example.productservice.ApiResponse;
import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orderitems")
public class OrderItemController {
    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderItemResponse>> create (
            @Valid @RequestBody CreateOrderItemRequest request, Long orderId){
        OrderItemResponse response = orderItemService.create(request, orderId);
        return ResponseEntity.ok(
                ApiResponse.success(
                        "OrderItem created successfully",
                        response
                )
        );
    }
}
