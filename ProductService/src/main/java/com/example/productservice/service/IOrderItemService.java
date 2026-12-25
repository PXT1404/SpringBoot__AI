package com.example.productservice.service;

import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;

public interface IOrderItemService {
    OrderItemResponse create (CreateOrderItemRequest request, Long orderId);
}
