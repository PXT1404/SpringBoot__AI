package com.iot.spring_learning_demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class LifeCycleDemoBean implements BeanNameAware, ApplicationContextAware, InitializingBean, DisposableBean {

    // 1. Instantiation
    public LifeCycleDemoBean() {
        System.out.println("1. Constructor: Khởi tạo instance");
    }

    // 2. Aware Interfaces
    @Override
    public void setBeanName(String name) {
        System.out.println("2. BeanNameAware: Tên bean là " + name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("3. ApplicationContextAware: Đã nhận ApplicationContext");
    }

    // 3. Initialization
    @PostConstruct
    public void postConstruct() {
        System.out.println("4. @PostConstruct: Chạy logic custom init");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("5. InitializingBean: Gọi afterPropertiesSet()");
    }

    // 4. Destruction (Khi tắt app)
    @PreDestroy
    public void preDestroy() {
        System.out.println("6. @PreDestroy: Dọn dẹp tài nguyên");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("7. DisposableBean: Gọi destroy()");
    }
}