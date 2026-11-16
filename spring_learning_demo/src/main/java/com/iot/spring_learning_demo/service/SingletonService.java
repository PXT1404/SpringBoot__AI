package com.iot.spring_learning_demo.service;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class SingletonService {
    public SingletonService() {

        System.out.println("Singleton Bean Created");

    }
}
