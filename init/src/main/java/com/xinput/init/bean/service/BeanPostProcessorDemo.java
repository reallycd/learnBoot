package com.xinput.init.bean.service;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.ApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.DispatcherServlet;

import java.util.concurrent.atomic.AtomicBoolean;

import javax.annotation.Priority;

@Component 
@AutoConfigureOrder(Ordered.HIGHEST_PRECEDENCE)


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
            System.out.println("  @_：" + 1);
        
        //System.out.println("BeanPostProcessorDemo postProcessBeforeInitialization 执行：" + beanName);
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if(beanName.contains("DispatcherServlet")){
                        dispatcherServlet(bean, beanName);
                                    System.out.println("  @__@;" + beanName);
                                            }

                return bean;
    }

    private void dispatcherServlet(Object bean, String beanName) {
        System.out.println("  执行: " + beanName);
       ApplicationContext context;
        DispatcherServlet dispatcherServlet=new DispatcherServlet();
                        // String themeResolverAttribute  = dispatcherServlet.getInitParameter("themeResolver");
        dispatcherServlet.setDetectAllHandlerExceptionResolvers(false);
       dispatcherServlet.setThrowExceptionIfNoHandlerFound(true);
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
