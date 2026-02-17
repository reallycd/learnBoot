package com.xinput.init.bean.service;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class PostConstructDemo {

    @PostConstruct
    public void init() {
        System.out.println("1️⃣ @PostConstruct 执行");
    }
}
