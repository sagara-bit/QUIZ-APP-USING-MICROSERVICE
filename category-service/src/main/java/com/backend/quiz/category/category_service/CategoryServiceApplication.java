package com.backend.quiz.category.category_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class CategoryServiceApplication {

	public static void main(String[] args) {
		// Force JVM timezone at runtime
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		System.out.println("JVM TimeZone: " + java.util.TimeZone.getDefault().getID());
		SpringApplication.run(CategoryServiceApplication.class, args);
	}

}
