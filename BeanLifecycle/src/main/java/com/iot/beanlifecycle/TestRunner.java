package com.iot.beanlifecycle;

import com.iot.beanlifecycle.service.ShoppingCartPrototype;
import com.iot.beanlifecycle.service.ShoppingCartSingleton;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    private final ApplicationContext context;

    public TestRunner(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        System.out.println("--- TEST SINGLETON ---");
        ShoppingCartSingleton sCart1 = context.getBean(ShoppingCartSingleton.class);
        ShoppingCartSingleton sCart2 = context.getBean(ShoppingCartSingleton.class);

        sCart1.addProduct("Laptop");
        System.out.println("Singleton Cart 1: " + sCart1.getProducts()); // [Laptop]
        System.out.println("Singleton Cart 2: " + sCart2.getProducts()); // [Laptop] - Nhìn thấy chung dữ liệu

        System.out.println("--- TEST PROTOTYPE ---");
        ShoppingCartPrototype pCart1 = context.getBean(ShoppingCartPrototype.class);
        ShoppingCartPrototype pCart2 = context.getBean(ShoppingCartPrototype.class);

        pCart1.addProduct("Smartphone");
        System.out.println("Prototype Cart 1: " + pCart1.getProducts()); // [Smartphone]
        System.out.println("Prototype Cart 2: " + pCart2.getProducts()); // [] - Dữ liệu độc lập
    }
}