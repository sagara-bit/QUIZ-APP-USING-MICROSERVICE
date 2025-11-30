package com.backend.quiz.quiz_service.quiz_service.cofig;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/v1/config")
public class ConfigTestControlller {
    // Add fallback value so app won't crash if config.value not found
    @Value("${config.value:DEFAULT_VALUE}")
    private String configValue;

    @GetMapping
    public String test() {
        return configValue;
    }
}
