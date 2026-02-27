package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // Marks this class as a REST controller
public class TestController {

    // Simple GET API at path /test
    @GetMapping("/test")
    public String testApi() {
        return "This is a test API!";
    }
}