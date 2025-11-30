package com.backend.quiz.quiz_service.quiz_service.functions;


import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDto {
    private  String Id;
    private  String title;
    private String description;
    private  boolean active;
}
