package com.xinput.init.controller;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@Component

@RestController 
public class DemoController {

        @GetMapping("/1")
            public String hello() {
                        return "DispatcherServlet Debug Works!";
            }
}

            