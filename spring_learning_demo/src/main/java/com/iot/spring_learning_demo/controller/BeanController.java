package com.iot.spring_learning_demo.controller;

import com.iot.spring_learning_demo.service.LifecycleService;
import com.iot.spring_learning_demo.service.PrototypeService;
import com.iot.spring_learning_demo.service.SingletonService;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bean")
public class BeanController {

    private final ApplicationContext context;

    private final LifecycleService lifecycleService;

    public BeanController(
            ApplicationContext context,
            LifecycleService lifecycleService
    ) {

        this.context = context;
        this.lifecycleService = lifecycleService;

    }

    @GetMapping("/lifecycle")
    public String lifecycle() {

        lifecycleService.execute();

        return "Lifecycle executed";

    }

    @GetMapping("/singleton")
    public boolean singleton() {

        SingletonService service1 =
                context.getBean(SingletonService.class);

        SingletonService service2 =
                context.getBean(SingletonService.class);

        return service1 == service2;

    }

    @GetMapping("/prototype")
    public boolean prototype() {

        PrototypeService service1 =
                context.getBean(PrototypeService.class);

        PrototypeService service2 =
                context.getBean(PrototypeService.class);

        return service1 == service2;

    }

}
