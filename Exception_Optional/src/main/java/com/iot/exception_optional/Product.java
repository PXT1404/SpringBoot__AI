package com.iot.exception_optional;


import com.iot.exception_optional.exception.InsufficientStockException;

import java.math.BigDecimal;

public class Product {

    private Long id;

    private String name;

    private BigDecimal price;

    private int stock;

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }

    public Product(Long id, String name, BigDecimal price, int stock) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void decreaseStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        if (stock < quantity) {
            throw new InsufficientStockException(
                    "Not enough stock for product: " + name
            );
        }

        stock -= quantity;
    }
}
