package com.iot.beanlifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.InitializingBean;

public class AppilicationLogger implements InitializingBean {
    public AppilicationLogger() {
        System.out.println("1. Constructor: ApplicationLogger được khởi tạo.");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("2. Dependence Injection: Hoàn tâất việc thêm các dependencies cho construction ");

    }

    @PostConstruct
    public void init(){
        System.out.println("3. @PostConstruct: Phương thức khởi tạo được gọi.");
    }

    @PreDestroy
    public void cleanup(){
        System.out.println("4. PreDestroy: Bean chuẩn bị được hủy khi tắt ứng dụng.");
    }
}
