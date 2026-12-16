package com.xinput.init.bean.service;

import java.beans.JavaBean;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Service;

@Service 
public class DelegatingMessageSource  {
    @Bean 
    public MessageSource messageSource() {
        return new ResourceBundleMessageSource();
            
            }

}
