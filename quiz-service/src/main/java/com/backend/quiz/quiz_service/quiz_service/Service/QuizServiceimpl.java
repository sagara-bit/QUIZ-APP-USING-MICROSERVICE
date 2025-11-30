package com.backend.quiz.quiz_service.quiz_service.Service;

import com.backend.quiz.quiz_service.quiz_service.collections.Quiz;
import com.backend.quiz.quiz_service.quiz_service.dto.CategoryDto;
import com.backend.quiz.quiz_service.quiz_service.dto.QuizDto;
import com.backend.quiz.quiz_service.quiz_service.repositories.QuizRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class QuizServiceimpl implements  QuizService{

    private Logger logger = LoggerFactory.getLogger(QuizServiceimpl.class);
    private  final QuizRepository quizRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;
    private  final CategoryServiceWebclientImpl categoryService;
    private StreamBridge streamBridge;

    public QuizServiceimpl(QuizRepository quizRepository, ModelMapper modelMapper, RestTemplate restTemplate, CategoryServiceWebclientImpl categoryService,StreamBridge streamBridge) {
        this.quizRepository = quizRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
        this.categoryService = categoryService;
        this.streamBridge = streamBridge;
    }

    @Override
    public QuizDto create(QuizDto quizDto) {
        Quiz quiz = modelMapper.map(quizDto,Quiz.class);
        quiz.setId(UUID.randomUUID().toString());

        // validate category
        String url ="lb://CATEGORY-SERVICE/api/v1/categories/"+quizDto.getCategoryId();

        // call to category service
        CategoryDto categoryDto = restTemplate.getForObject(url,CategoryDto.class);

        assert categoryDto != null;
        logger.info("category exists::{}", categoryDto.getTitle());

        Quiz savedQuiz = quizRepository.save(quiz);
        QuizDto quizDto1 = modelMapper.map(savedQuiz,QuizDto.class);
        quizDto1.setCategoryDto(categoryDto);
        publicQuizCreateEvent(quizDto1);
        return quizDto1;
    }

    //event publish
    private void publicQuizCreateEvent(QuizDto quizDto) {
        logger.info("publicQuizCreateEvent going to publish event");
      var success =  this.streamBridge.send("quizCreatedBinding-out-0",quizDto);
        if(success){
            logger.info("publish event published successfully");
        }else {
            logger.info("publish event published failed");
        }
    }


    @Override
    public QuizDto update(String quizId, QuizDto quizDto) {
       Quiz quiz= quizRepository.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
       quiz.setTitle(quizDto.getTitle());
       quiz.setDescription(quizDto.getDescription());
       quiz.setMaxMarks(quizDto.getMaxMarks());
       quiz.setTimeLimit(quizDto.getTimeLimit());
       quiz.setCreatedBy(quizDto.getCreatedBy());
       quiz.setNoOfQuestions(quizDto.getNoOfQuestions());
       quiz.setImageUlr(quizDto.getImageUlr());
       quiz.setLive(quizDto.getLive());
       quiz.setPassingMarks(quizDto.getPassingMarks());
       quiz.setCategoryId(quizDto.getCategoryId());
       Quiz quiz1 = quizRepository.save(quiz);
        return modelMapper.map(quiz1,QuizDto.class);
    }

    @Override
    public void delete(String quizId) {
        Quiz quiz= quizRepository.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
        quizRepository.delete(quiz);
    }

    @Override
    public List<QuizDto> findAll() {
        List<Quiz> all = quizRepository.findAll();
        //gettig category of all quizz
        // replace categoryId to categoryId after comman
        List<QuizDto> quizDtos= all.stream().map(quiz -> {
            String categoryId = quiz.getCategoryId();
            QuizDto quizDto = modelMapper.map(quiz,QuizDto.class);
            CategoryDto categoryDto = null;
          CategoryDto categoryDto1 = this.categoryService.findById(categoryId);
          quizDto.setCategoryDto(categoryDto1);
            return quizDto;
        }).toList();
        return  quizDtos;
    }

    @Override
    public QuizDto findById(String quizId) {
        Quiz quiz = quizRepository.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
        QuizDto quizDto = modelMapper.map(quiz,QuizDto.class);
        String categoryId = quiz.getCategoryId();
        String url = "lb://CATEGORY-SERVICE/api/v1/categories/"+categoryId;
        logger.info(url,"url");
        //call for the category srvice
       CategoryDto categoryDto= restTemplate.getForObject(url, CategoryDto.class);
       quizDto.setCategoryDto(categoryDto);
        return quizDto;
    }

    @Override
    public List<QuizDto> findByCategory(String categoryId) {
        List<Quiz> all = quizRepository.findByCategoryId(categoryId);
        return all.stream().map(quiz -> modelMapper.
                map(quiz,QuizDto.class)).toList();
    }
}
