package com.backend.quiz.quiz_service.quiz_service.Service;


import com.backend.quiz.quiz_service.quiz_service.dto.CategoryDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class CategoryServiceWebclientImpl implements  CategoryService {


    private final RestTemplate restTemplate;
    private  final WebClient.Builder webClientBuider;
    private  final ModelMapper modelMapper;
    private  final WebClient webClient;

    public CategoryServiceWebclientImpl(RestTemplate restTemplate, WebClient.Builder webClientBuider, ModelMapper modelMapper) {
        this.restTemplate = restTemplate;
        this.webClientBuider = webClientBuider;
        this.modelMapper = modelMapper;
       this.webClient = webClientBuider.baseUrl("lb://CATEGORY-SERVICE").build();
    }

    @Override
    public CategoryDto findById(String categoryId) {

        try {
        CategoryDto categoryDto  = this.webClient.get()
                    .uri("/api/v1/categories/{categoryId}", categoryId)
                    .retrieve()
                    .bodyToMono(CategoryDto.class)
                    .block();
        return  categoryDto;
        } catch (Exception e) {
            // Log the error (or use logger instead of printStackTrace in production)
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<CategoryDto> findAll() {
        return this.webClient.get()
                .uri("/api/v1/categories").retrieve()
                .bodyToFlux(CategoryDto.class)
                .collectList()
                .block();
    }

    @Override
    public CategoryDto create(CategoryDto categoryDto) {
        return this.webClient.post()
                .uri("/api/v1/categories")
                .bodyValue(categoryDto)
                .retrieve()
                .bodyToMono(CategoryDto.class)
                .block();
    }

    @Override
    public CategoryDto update(String categoryId, CategoryDto categoryDto) {
        return this.webClient.put().uri("/api/v1/categories",categoryId)
                .bodyValue(categoryDto)
                .retrieve()
                .bodyToMono(CategoryDto.class)
                .block();
    }

    @Override
    public void delete(String categoryId) {
        this.webClient.delete()
                .uri("/api/v1/categories/{categoryId}",categoryId)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
