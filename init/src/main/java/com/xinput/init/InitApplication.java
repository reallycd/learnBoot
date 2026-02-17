package com.xinput.init;

import com.apple.eawt.Application;
import com.xinput.init.bean.service.ApplicationContextInitializerDemo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InitApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Application.class);
        // 手动添加 Initializer
        app.addInitializers(new ApplicationContextInitializerDemo());
        SpringApplication.run(InitApplication.class, args);
    }
}
