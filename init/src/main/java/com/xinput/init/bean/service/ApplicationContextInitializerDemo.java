package com.xinput.init.bean.service;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @since
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ApplicationContextInitializerDemo implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    public ApplicationContextInitializerDemo() {
        System.out.println("ApplicationContextInitializerDemo 构造函数执行");
    }
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        System.out.println("ApplicationContextInitializerDemo initialize 执行");
    }
}
