package com.backend.quiz.quiz_service.quiz_service;

import com.backend.quiz.quiz_service.quiz_service.collections.Quiz;
import com.backend.quiz.quiz_service.quiz_service.repositories.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;

import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class QuizServiceApplication implements CommandLineRunner {

	@Autowired
	private QuizRepository quizRepository;
	public static void main(String[] args) {
		SpringApplication.run(QuizServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//	Quiz quiz =	Quiz.builder().id(UUID.randomUUID().toString())
//				.title("python basic quiz")
//				.description("This is python basic quiz")
//				.maxMarks(100)
//				.timeLimit(30)
//				.createdBy("Durgesh")
//				.noOfQuestions(10)
//				.imageUlr("https://plus.unsplash.com/premium_photo-1668736594225-55e292fdd95e?q=80&w=880&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
//				.live(true)
//				.passingMarks(30)
//				.build();

//		Quiz quiz1 = quizRepository.save(quiz);
//		System.out.println("quiz1"+quiz1);
	}
}
