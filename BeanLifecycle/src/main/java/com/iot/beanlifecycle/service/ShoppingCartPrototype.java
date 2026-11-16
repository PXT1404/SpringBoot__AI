package com.iot.beanlifecycle.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class ShoppingCartPrototype {
    private List<String> products = new ArrayList<>();

    public void addProduct(String product){
        products.add(product);
    }

    public List<String> getProducts() {
        return products;
    }
}
