package com.example.productservice.repository;

import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.Product;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryOrderItemRepository implements OrderItemRepository{
    private final ConcurrentHashMap<Long, OrderItem> orderItems =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public OrderItem save(OrderItem orderItem) {
        OrderItem saveOrderItem = orderItem;
        if (orderItem.id() == null){
            Long newId = idGenerator.incrementAndGet();
            saveOrderItem = new OrderItem(
                    newId,
                    orderItem.orderId(),
                    orderItem.productId(),
                    orderItem.unitPrice(),
                    orderItem.quantity(),
                    orderItem.subtotal(),
                    orderItem.createdAt(),
                    orderItem.updatedAt()
            );
        }
        orderItems.put(saveOrderItem.id(), saveOrderItem);
        return saveOrderItem;
    }
}
