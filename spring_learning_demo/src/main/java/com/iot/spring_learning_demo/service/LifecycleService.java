package com.iot.spring_learning_demo.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifecycleService {
    public LifecycleService (){
        System.out.println("1. Constructor");
    }

    @PostConstruct
    public void init(){
        System.out.println("2. PostConstruct");
    }

    public void execute(){
        System.out.println("3. Bean is working");
    }
    @PreDestroy
    public void destroy(){
        System.out.println("4. PreDestroy");
    }

}
