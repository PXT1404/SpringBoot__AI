package com.example.productservice.repository;

import com.example.productservice.model.OrderItem;
import com.example.productservice.model.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderItemRepository implements IOrderItemRepository {
    private final ConcurrentHashMap<Long, OrderItem> orderItems =
            new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public OrderItem save(OrderItem orderItem, BigDecimal price, BigDecimal subtotal) {
        LocalDateTime now = LocalDateTime.now();
        OrderItem toSave = orderItem;

        if (orderItem.id() == null ) {
            Long newId = idGenerator.incrementAndGet();

            toSave = new OrderItem(
                    newId,
                    orderItem.orderId(),
                    orderItem.productId(),
                    orderItem.quantity(),
                    price,
                    subtotal,
                    now,
                    now
            );
        } else {
            OrderItem existing = orderItems.get(orderItem.id());
            LocalDateTime createdAt = existing != null ? existing.createAt() : orderItem.createAt();
            toSave = new OrderItem(
                    orderItem.id(),
                    orderItem.orderId(),
                    orderItem.productId(),
                    orderItem.quantity(),
                    price,
                    subtotal,
                    createdAt,
                    now
            );
        }

        orderItems.put(toSave.id(), toSave);
        return toSave;
    }
}

