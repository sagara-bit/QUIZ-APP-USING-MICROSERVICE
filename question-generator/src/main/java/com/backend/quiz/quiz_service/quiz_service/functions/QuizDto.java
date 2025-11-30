package com.backend.quiz.quiz_service.quiz_service.functions;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuizDto {
    private  String id;
    private  String  title;
    private  String description;
    private  Integer maxMarks;
    private  Integer timeLimit;
    private String createdBy;
    private Integer noOfQuestions;
    private  String imageUlr;
    private Boolean live;
    private Integer passingMarks;
    private  String categoryId;
    private CategoryDto categoryDto;
}
