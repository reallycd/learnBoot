package com.xinput.init.bean.service;

import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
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
public class ApplicationContextInitializerDemo3 implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    public ApplicationContextInitializerDemo3() {
        System.out.println("ApplicationContextInitializerDemo3 构造函数执行");
    }
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        applicationContext.getBeanFactory().addBeanPostProcessor(new BeanPostProcessorDemo());
        
                // 方式二：如果需要更早期的干预（如修改 BeanDefinition），可以注册 BeanFactoryPostProcessor
                        // applicationContext.addBeanFactoryPostProcessor(new BeanFactoryPostProcessor());
                            System.out.println("ApplicationContextInitializerDemo3 initialize 执行2");
    }
    
}
