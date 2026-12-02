package com.iot.exception_optional.bai5.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private Long id;
    private Long userId;
    private List<OrderItem> items;
    private BigDecimal total;

    public Order() {
        this.items = new ArrayList<>();
        this.total = BigDecimal.ZERO;
    }

    public Order(List<OrderItem> items) {
        this.items = items;
        this.total = BigDecimal.ZERO;
    }

    public Order(List<OrderItem> items, BigDecimal total) {
        this.items = items;
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}