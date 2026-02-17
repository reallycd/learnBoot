package com.xinput.init.bean.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ApplicationRunnerDemo implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) {
        System.out.println("3️⃣ ApplicationRunner.run() 执行");
    }
}
