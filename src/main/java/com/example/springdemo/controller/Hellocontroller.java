package com.example.springdemo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@RestController
public class Hellocontroller {
    @RequestMapping("/hello")
    public String hello(){
        System.out.println("Hello");
        //作用：在网页端返回 Hello World,路径：localhost:8080/hello
        return "Hello World";
    }
}
