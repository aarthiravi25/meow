package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class contoller {

    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot!";
    }
}