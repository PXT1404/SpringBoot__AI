package com.example.productservice.service;

import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.exception.OrderItemNotFoundException;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.OrderItemMapper;
import com.example.productservice.model.OrderItem;
import com.example.productservice.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class OrderItemService implements IOrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final OrderItemMapper orderItemMapper;
    private final ProductService productService;

    public OrderItemService(OrderItemRepository orderItemRepository, OrderItemMapper orderItemMapper, ProductService productService) {
        this.orderItemRepository = orderItemRepository;
        this.orderItemMapper = orderItemMapper;
        this.productService = productService;
    }

    @Override
    public OrderItemResponse create(CreateOrderItemRequest request, Long orderId) {
        if(request == null){
            throw new IllegalArgumentException("OrderItem can not be null");
        }

        OrderItem orderItem = orderItemMapper.toOrderItem(request, orderId);

        ProductResponse productResponse = productService.findById(orderItem.productId());

        if (productResponse == null){
            throw new ProductNotFoundException("ProdutResponse can not be null");
        }
        if(productResponse.quantity() < orderItem.quantity()){
            throw new OrderItemNotFoundException("Không đủ tồn kho");
        }

        BigDecimal subtotal = productResponse.price().multiply(BigDecimal.valueOf(orderItem.quantity()));

        OrderItem savedOrderItem = orderItemRepository.save(orderItem, productResponse.price(),subtotal);

        return orderItemMapper.toResponse(savedOrderItem);
    }
}
