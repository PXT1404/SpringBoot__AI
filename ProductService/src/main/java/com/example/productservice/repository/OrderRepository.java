package com.example.productservice.repository;

import com.example.productservice.model.Order;
import com.example.productservice.model.OrderStatus;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository implements IOrderRepository{

    private final ConcurrentHashMap<Long, Order> orders =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Order save(Order order) {
        Order savedOrder = order;

        if (order.getId() == null){
            Long newId = idGenerator.incrementAndGet();
            savedOrder = new Order(
                    newId,
                    order.getUserId(),
                    order.getItems(),
                    order.getSubtotal(),
                    order.getStatus(),
                    order.getCreateAt(),
                    order.getUpdateAt()
            );
        } else {
            savedOrder = new Order(
                    order.getId(),
                    order.getUserId(),
                    order.getItems(),
                    order.getSubtotal(),
                    order.getStatus(),
                    order.getCreateAt(),
                    order.getUpdateAt()
            );
        }
        if (savedOrder.getSubtotal() != null && savedOrder.getSubtotal().compareTo(BigDecimal.ZERO) > 0) {
            savedOrder.setStatus(OrderStatus.CONFIRMED);
        } else {
            savedOrder.setStatus(OrderStatus.CANCELLED);
        }

        orders.put(savedOrder.getId(), savedOrder);

        return savedOrder;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }
}
