package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    
    @GetMapping("/user")
    public Map<String, String> user() {
        Map<String, String> response = new HashMap<>();
        response.put("name", "Durga");
        response.put("role", "Builder");
        response.put("goal", "Build empire");
        response.put("focus", "Discipline");
        return response;
    }
}
