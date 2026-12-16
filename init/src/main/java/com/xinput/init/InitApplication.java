package com.xinput.init;
import com.xinput.init.bean.service.ApplicationContextInitializerDemo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InitApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(InitApplication.class);
        // 手动添加 Initializer
        app.addInitializers(new ApplicationContextInitializerDemo());
        // ❌ 错误示范：创建了 SpringApplication 但没用它启动，或者 add 错了对象
        // public static void main(String[] args) {
            // 场景 A：add 到了一个局部变量，但 run 的是另一个新创建的实例
            // 但是下面这行创建了一个全新的 app2，它里面没有 MyApiInitializer。SpringApplication.run(Application.class, args); 
            //app.run(InitApplication.class, args);
            app.run(args);
}
}
