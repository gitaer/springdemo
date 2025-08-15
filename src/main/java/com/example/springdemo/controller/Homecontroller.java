package com.example.springdemo.controller;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Homecontroller {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hello from Spring Boot!");
        return "home";
    }
    // 在HomeController中添加
    @GetMapping("/about")
    public String about() {
        return "about";
    }

}
