package com.xinput.init.bean.service;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class BeanPostProcessorDemo implements BeanPostProcessor {

    private static final AtomicBoolean INITIALIZED = new AtomicBoolean(false);

    /**
     * 在任何 Bean 初始化之前执行（只执行一次）
     */
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        // 保证只初始化一次
        if (INITIALIZED.compareAndSet(false, true)) {
            System.out.println("BeanPostProcessorDemo postProcessBeforeInitialization 执行成功：" + beanName);
            doInit();
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        return bean;
    }

    private void doInit() {
        System.out.println("=== InitProcessor 开始初始化基础组件 ===");
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("=== InitProcessor 初始化完成 ===");
    }
}
