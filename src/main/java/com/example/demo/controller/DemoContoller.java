package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoContoller {

    @GetMapping("/get")
    public String get() {
        System.out.println("Request on controller");
        return "Hello from Sprinboot";
    }

    
}
