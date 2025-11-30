package com.backend.quiz.quiz_service.quiz_service.Service;

import com.backend.quiz.quiz_service.quiz_service.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    CategoryDto findById(String categoryId);
    List<CategoryDto> findAll();
    CategoryDto create(CategoryDto categoryDto);
    CategoryDto update(String categoryId,CategoryDto categoryDto);
    void delete(String categoryId);
}
