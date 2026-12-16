package com.xinput.init.bean.service;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.InstantiationAwareBeanPostProcessor;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class InstantiationAwareBeanPostProcessorDemo implements InstantiationAwareBeanPostProcessor {

    private static final AtomicBoolean INITIALIZED = new AtomicBoolean(false);

    @Override
    public Object postProcessBeforeInstantiation(Class<?> beanClass, String beanName) throws BeansException {
        // 保证只初始化一次
        if (INITIALIZED.compareAndSet(false, true)) {
            System.out.println("InstantiationAwareBeanPostProcessorDemo postProcessBeforeInstantiation 执行：" + beanName);
            doInit();
        }
       // if (beanName.codePointCount(0, 5) == 5) {
            System.out.println("@iii__：" + beanName);
        
        //System.out.println("InstantiationAwareBeanPostProcessorDemo postProcessBeforeInstantiation 执行：" + beanName);
        return null;
    }


    private void doInit() {
        System.out.println("=== InstantiationAwareBeanPostProcessorDemo 开始初始化基础组件 ===");
        try {
            Thread.sleep(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("=== InstantiationAwareBeanPostProcessorDemo 初始化完成 ===");
    }
}
