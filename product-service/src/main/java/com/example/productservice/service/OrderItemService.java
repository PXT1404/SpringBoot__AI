package com.example.productservice.service;

import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.ProductStatus;
import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.OrderItemMapper;
import com.example.productservice.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderItemService {
    private final ProductService productService;
    private final OrderItemMapper orderItemMapper;
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(ProductService productService, OrderItemMapper orderItemMapper, OrderItemRepository orderItemRepository) {
        this.productService = productService;
        this.orderItemMapper = orderItemMapper;
        this.orderItemRepository = orderItemRepository;
    }

    public OrderItemResponse create (CreateOrderItemRequest request){
        if(request == null ){
            throw new IllegalArgumentException("Chua co thong tin san pham");
        }
        if (request.orderId() == null) {
            throw new IllegalArgumentException("Order id is required");
        }

        if (request.productId() == null) {
            throw new IllegalArgumentException("Product id is required");
        }

        if (request.quantity() == null || request.quantity() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than 0"
            );
        }

        if(request.productId() == null){
            throw new IllegalArgumentException("Product id not null");
        }

        ProductResponse productResponse = productService.findById(request.productId());

        if(productResponse.status()!= ProductStatus.ACTIVE){
            throw new ProductNotFoundException("Product id " + request.productId() + "cannot buy");
        }
        BigDecimal subtotal = productResponse.price()
                .multiply(BigDecimal.valueOf(request.quantity()));

        OrderItem orderItem = new OrderItem(
                null,
                request.orderId(),
                request.productId(),
                productResponse.price(),
                request.quantity(),
                subtotal,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        OrderItem saved = orderItemRepository.save(orderItem);

        return orderItemMapper.toResponse(saved);

    }
}
