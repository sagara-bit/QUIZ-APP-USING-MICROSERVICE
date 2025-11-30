package com.backend.quiz.quiz_service.quiz_service.collections;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "quizzes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Quiz {
    @Id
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

}
