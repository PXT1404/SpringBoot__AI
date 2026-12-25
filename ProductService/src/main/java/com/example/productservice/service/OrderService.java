package com.example.productservice.service;

import com.example.productservice.dto.request.CreateOrderItemRequest;
import com.example.productservice.dto.request.CreateOrderRequest;
import com.example.productservice.dto.response.OrderItemResponse;
import com.example.productservice.dto.response.OrderResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.exception.OrderItemNotFoundException;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.OrderItemMapper;
import com.example.productservice.mapper.OrderMapper;
import com.example.productservice.model.Order;
import com.example.productservice.model.OrderItem;
import com.example.productservice.model.ProductStatus;
import com.example.productservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService{
    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;
    private final OrderItemService orderItemService;
    private final OrderItemMapper orderItemMapper;

    public OrderService(OrderMapper orderMapper, OrderRepository orderRepository, OrderItemService orderItemService, OrderItemMapper orderItemMapper) {
        this.orderMapper = orderMapper;
        this.orderRepository = orderRepository;
        this.orderItemService = orderItemService;
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    public OrderResponse create(CreateOrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            throw new IllegalArgumentException("Request and items cannot be null or empty");
        }

        // 1. Lưu Order trước để có orderId (nếu dùng @Transactional sau này thì lỗi sẽ tự rollback)
        Order order = orderMapper.toOrder(request);
        Order savedOrder = orderRepository.save(order);

        // 2. Tạo danh sách OrderItem và cộng dồn subtotal
        BigDecimal subtotal = BigDecimal.ZERO;
        List<OrderItem> savedOrderItems = new ArrayList<>();

        for (CreateOrderItemRequest item : request.items()) {
            OrderItemResponse orderItem = orderItemService.create(item, savedOrder.getId());
            if (orderItem == null) {
                throw new OrderItemNotFoundException("OrderItem cannot be null");
            }

            OrderItem savedOrderItem = orderItemMapper.toOrderItem(orderItem);
            subtotal = subtotal.add(savedOrderItem.subtotal());
            savedOrderItems.add(savedOrderItem);
        }

        // 3. Gán items + subtotal vào savedOrder rồi lưu lại
        savedOrder.setItems(savedOrderItems);
        savedOrder.setSubtotal(subtotal); // đổi thành setTotalAmount nếu bạn dùng tên đó
        Order finalOrder = orderRepository.save(savedOrder);

        return orderMapper.toResponse(finalOrder);
    }

}
