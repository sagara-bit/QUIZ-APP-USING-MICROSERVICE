package com.backend.quiz.quiz_service.quiz_service.function;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;
import java.util.function.Supplier;

@Configuration
public class InformationService {

    @Bean
    public Supplier<String> getInformation(){
        return () -> "Hello World";
    }

    @Bean
    public Consumer<String> acknowledgeInformation(){

        return information ->{
          System.out.println(information);
        };
    }

}
