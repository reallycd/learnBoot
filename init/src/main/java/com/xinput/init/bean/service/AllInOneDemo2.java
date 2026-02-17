package com.xinput.init.bean.service;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class AllInOneDemo2 implements InitializingBean, ApplicationRunner, SmartInitializingSingleton {

    @PostConstruct
    public void postConstruct() {
        System.out.println("AllInOneDemo2 @PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("AllInOneDemo2 InitializingBean.afterPropertiesSet() 执行");
    }

    @Override
    public void run(ApplicationArguments args) {
        System.out.println("AllInOneDemo2 ApplicationRunner.run() 执行");
    }

    @Override
    public void afterSingletonsInstantiated() {
        System.out.println("AllInOneDemo2 SmartInitializingSingleton.afterSingletonsInstantiated() 执行");
    }
}
