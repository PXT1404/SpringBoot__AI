package com.iot.exception_optional.bai4;

import java.math.BigDecimal;

public class OrderService {
    private void validate(Order order) {
        if (order == null) throw new InvalidOrderException(" Order cannot be null");

        if (order.getItems() == null || order.getItems().size() == 0)
            throw new InvalidOrderException("Order Items cannot be null");
    }

    private BigDecimal calculateItem(OrderItem item) {
        if (item.getPrice() == null) {
            throw new InvalidOrderException("Order item price must not be null");
        }
        if (item.getQuantity() <= 0) {
            throw new InvalidOrderException("Order item quantity must be greater than 0");
        }
        return item.getPrice().subtract(BigDecimal.valueOf(item.getQuantity()));
    }

    private BigDecimal calculateOrderTotal(Order order) {
        return order.getItems().stream()
                .filter(item -> item != null)
                .map(this::calculateItem)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void validateTotal(BigDecimal total) {
        if (total == null || total.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidOrderException("Order total must be greater than 0");
        }
    }

    public void process(Order order) {

        validate(order);
        BigDecimal total = calculateOrderTotal(order);
        validateTotal(total);

        order.setTotal(total);

        System.out.println("SUCCESS");

    }


}
