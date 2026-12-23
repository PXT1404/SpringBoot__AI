package com.example.productservice.repository;

import com.example.productservice.domain.Order;
import com.example.productservice.domain.OrderItem;
import com.example.productservice.domain.OrderStatus;
import com.example.productservice.domain.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryOrderRepository implements OrderRepository {

    private final ConcurrentHashMap<Long, Order> orders =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Order save(Order order) {

        Order savedOrder = order;

        if (order.id() == null) {
            Long newId = idGenerator.incrementAndGet();

            savedOrder = new Order(
                    newId,
                    order.userId(),
                    order.orderItems(),
                    order.shippingAddressId(),
                    order.promotionCode(),
                    order.status(),
                    order.subtotal(),
                    order.discountAmount(),
                    order.total(),
                    order.createdAt(),
                    order.updatedAt()
            );
        }

        orders.put(savedOrder.id(), savedOrder);

        return savedOrder;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }
}
