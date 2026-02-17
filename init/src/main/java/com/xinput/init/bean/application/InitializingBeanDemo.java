package com.xinput.init.bean.application;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class InitializingBeanDemo implements InitializingBean {

    @Override
    public void afterPropertiesSet() {
        System.out.println("2️⃣ InitializingBean.afterPropertiesSet() 执行");
    }
}
