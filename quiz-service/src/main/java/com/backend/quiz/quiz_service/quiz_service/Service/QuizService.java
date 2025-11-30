package com.backend.quiz.quiz_service.quiz_service.Service;

import com.backend.quiz.quiz_service.quiz_service.dto.QuizDto;

import java.util.List;

public interface QuizService {

    QuizDto create(QuizDto quizDto);
    QuizDto update (String quizId, QuizDto quizDto);
    void delete(String quizId);
    List<QuizDto> findAll();
    QuizDto findById(String quizId);
    List<QuizDto> findByCategory(String categoryId);
}
