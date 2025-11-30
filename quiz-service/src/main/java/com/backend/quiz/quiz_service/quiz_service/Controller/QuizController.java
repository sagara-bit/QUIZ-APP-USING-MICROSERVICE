package com.backend.quiz.quiz_service.quiz_service.Controller;


import com.backend.quiz.quiz_service.quiz_service.Service.QuizService;
import com.backend.quiz.quiz_service.quiz_service.dto.QuizDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    public ResponseEntity<QuizDto> create(@RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.create(quizDto), HttpStatus.CREATED);
    }

    @PutMapping("/{quizId}")
    public  ResponseEntity<QuizDto> update(@PathVariable("quizId") String quizId,@RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.update(quizId,quizDto),HttpStatus.OK);
    }

    //dete

    @DeleteMapping("/{quizId}")
    public ResponseEntity<Void> delete(@PathVariable("quizId") String quizId){
        quizService.delete(quizId);
        return  new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //get all
    @GetMapping
    public ResponseEntity<List<QuizDto>> findAll(){
        return  new ResponseEntity<>(quizService.findAll(),HttpStatus.OK);
    }

    //get by id
    @GetMapping("/{quizId}")
    public  ResponseEntity<QuizDto> findById(@PathVariable("quizId") String quizId){
        return new ResponseEntity<>(quizService.findById(quizId),HttpStatus.OK);

    }

    //get by category

    @GetMapping("/category/{categoryId}")
    public  ResponseEntity<List<QuizDto>> findByCategory(@PathVariable("categoryId") String categoryId){
        return new ResponseEntity<>(quizService.findByCategory(categoryId),HttpStatus.OK);
    }

}
