package com.backend.quiz.quiz_service.quiz_service.Service;

import com.backend.quiz.quiz_service.quiz_service.dto.CategoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "category-service", url = "lb://CATEGORY-SERVICE/api/v1")
public interface CategoryServiceFeign {

    @GetMapping("/categories")
    List<CategoryDto> findAll();
    @GetMapping("/categories/{categoryId}")
    CategoryDto findById(@PathVariable String categoryId);
    @PostMapping("/categories")
    CategoryDto create(@RequestBody CategoryDto categoryDto);
    @PutMapping("/categories/{categoryId}")
    CategoryDto update(@PathVariable String categoryId,@RequestBody CategoryDto categoryDto);

    //delete Category
    @DeleteMapping("/categories/{categoryId}")
    void  delete(@PathVariable String categoryId);
}
