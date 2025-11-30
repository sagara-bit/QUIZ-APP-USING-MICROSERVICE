package com.backend.quiz.quiz_service.quiz_service.functions;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;
import java.util.function.Function;

@Configuration
public class QuizService {
    @Bean
    public Function<QuizDto,String> getQuizBinding(){
        return quizDto -> {
            return  "quiz created successfully";
        };
    }
}
