package com.example.streamapidemo.bai5;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class OrderService {
    private final List<Order> orders;

    public OrderService(List<Order> orders) {
        this.orders = orders;
    }
    public List<Order> getAll(){
        return orders.stream()
                .toList();
    }

    public List<Order> ordersByUser(Long userId) {
        if (userId == null) return List.of();

        return orders.stream()
                .filter(order -> Objects.equals(order.getUserId(), userId))
                .toList();
    }

    public Map<Order.Status, Long> countOrderByStatus (){
        return orders.stream()
                .filter(order -> order.getStatus() != null)
                .collect(Collectors.groupingBy(
                        Order::getStatus,
                        Collectors.counting()
                ));
    }

    public BigDecimal getTotalCompletedRevenue(){
        return orders.stream()
                .filter(order -> order.getStatus() == Order.Status.COMPLETED)
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<Long, BigDecimal> getTotalUserRevenue(){
        return orders.stream()
                .filter(order -> order.getUserId() != null &&
                        order.getTotalAmount() != null &&
                        order.getStatus() == Order.Status.COMPLETED)

                .collect(Collectors.groupingBy(
                        Order::getUserId,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Order::getTotalAmount,
                                BigDecimal::add
                        )
                ));
    }

    public List<Order> top5TotalAmoutMax (){
        return orders.stream()
                .filter(order -> order.getStatus() == Order.Status.COMPLETED)
                .sorted(Comparator.comparing(Order::getTotalAmount).reversed())
                .limit(5)
                .toList();
    }

    public Optional<Order> getNewestOrder(){
        return orders.stream()
                .filter(order -> order.getStatus() != null)
                .max(Comparator.comparing(Order::getCreatedAt));
    }

    public Map<LocalDate, List<Order>> groupOrderByDate (){
        return orders.stream()
                .filter(order -> order.getStatus() != null)
                .collect(Collectors.groupingBy(
                        order -> order.getCreatedAt().toLocalDate(),
                        TreeMap::new,
                        Collectors.toList()
                ));
    }

    public Map<LocalDate, Long> countOrderByDate (){
        return orders.stream()
                .filter(order -> order.getStatus() != null)
                .collect(Collectors.groupingBy(
                        order -> order.getCreatedAt().toLocalDate(),
                        TreeMap::new,
                        Collectors.counting()
                ));
    }

    public Map<LocalDate, BigDecimal> getTotalAmountByDate (){
        return orders.stream()
                .filter(order -> order.getStatus() == Order.Status.COMPLETED)
                .collect(Collectors.groupingBy(
                        order -> order.getCreatedAt().toLocalDate(),
                        TreeMap::new,
                        Collectors.reducing(BigDecimal.ZERO, Order::getTotalAmount, BigDecimal::add)
                ));
    }

    public Optional<Map.Entry<Long, BigDecimal>> getUserWithMaxCompletedAmount() {
        return getTotalUserRevenue().entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }
}
