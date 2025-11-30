package com.backend.quiz.quiz_service.quiz_service.repositories;

import com.backend.quiz.quiz_service.quiz_service.collections.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface QuizRepository extends MongoRepository<Quiz,String> {
    List<Quiz> findByTitle(String title);
    List<Quiz> findByCategoryId(String categoryId);
}
