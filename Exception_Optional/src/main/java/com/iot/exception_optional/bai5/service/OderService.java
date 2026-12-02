package com.iot.exception_optional.bai5.service;

import com.iot.exception_optional.bai4.InvalidOrderException;
import com.iot.exception_optional.bai5.exception.InsufficientStockException;
import com.iot.exception_optional.bai5.exception.OrderNotFoundException;
import com.iot.exception_optional.bai5.exception.ProductNotFoundException;
import com.iot.exception_optional.bai5.exception.UserNotFoundException;
import com.iot.exception_optional.bai5.model.Order;
import com.iot.exception_optional.bai5.model.OrderItem;
import com.iot.exception_optional.bai5.model.Product;
import com.iot.exception_optional.bai5.model.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class OderService {
    private final List<Order> orders;

    public OderService(List<Order> orders, List<User> users, List<Product> products) {
        this.orders = orders;
        this.users = users;
        this.products = products;
    }

    private final List<User> users;

    private final List<Product> products;

    public void create(Order order) {
        validateOrderInput(order);
        validateUser(order);
        BigDecimal total = calculateOrderTotal(order);
        validateTotalAmount(total);

        orders.add(order);
    }
    private void updateStockProduct(OrderItem item){
        Product product = findProductAndCheckStock(item);
        product.setStock(product.getStock() - item.getQuantity());

    }
    private void validateTotalAmount(BigDecimal total) {
        if(total == null || total.compareTo(BigDecimal.ZERO) <=0){
            throw new InvalidOrderException("Total must be than 0");
        }
    }
    private BigDecimal calculateOrderTotal(Order order) {
        return order.getItems().stream()
                .filter(item -> item != null)
                .map(this::calculateItem)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal calculateItem(OrderItem item) {
        Product product = findProductAndCheckStock(item);
        return product.getPrice().subtract(BigDecimal.valueOf(item.getQuantity()));
    }

    private void validateOrderInput(Order order) {
        if (order == null) {
            throw new InvalidOrderException("Order cannot be null");
        }
        if (order.getId() == null) {
            throw new InvalidOrderException("Order id cannot be null");
        }
        if (order.getUserId() == null) {
            throw new InvalidOrderException("User id cannot be null");
        }
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new InvalidOrderException("Order must contain at least one item");
        }
    }

    private void validateUser(Order order) {
        users.stream()
                .filter(user -> user.getId().equals(order.getUserId()))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User not found: " + order.getUserId()));
    }

    private Product findProductAndCheckStock(OrderItem item) {
        Product product = products.stream()
                .filter(p -> item.getProductId().equals(p.getId()))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + item.getProductId()));

        if (product.getStock() == null || product.getStock() < item.getQuantity()) {
            throw new InsufficientStockException(
                    "Insufficient stock for product id: " + product.getId()
                            + ", requested: " + item.getQuantity()
                            + ", available: " + product.getStock()
            );
        }
        return product;
    }
}
