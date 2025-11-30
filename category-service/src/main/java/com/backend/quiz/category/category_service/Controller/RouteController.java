package com.backend.quiz.category.category_service.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/config")
public class RouteController {
    @Value("${config.value}")
   private String configValue;
    @GetMapping
    public String configValue(){
        return  configValue;
    }
}
