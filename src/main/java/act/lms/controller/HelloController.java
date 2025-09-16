package com.example.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/")
    public String hello() {
        return "Hello World from Spring Boot 3.4!";
    }
    
    @GetMapping("/api/hello")
    public String apiHello() {
        return "Hello from API!";
    }
}