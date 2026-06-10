package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// this class answers web requests and sends back plain text
@RestController
public class HelloController {

    // when someone visits "/", run this method
    @RequestMapping("/")
    String hello() {
        // this text is sent back to the visitor
        return "Hello World, Spring Boot!";
    }

}