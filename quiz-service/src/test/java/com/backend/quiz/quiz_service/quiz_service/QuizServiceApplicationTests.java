package com.backend.quiz.quiz_service.quiz_service;

import com.backend.quiz.quiz_service.quiz_service.Service.CategoryServiceFeign;
import com.backend.quiz.quiz_service.quiz_service.dto.CategoryDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.List;

@SpringBootTest
class QuizServiceApplicationTests {


	@Autowired
	private CategoryServiceFeign categoryServiceFeign;

	@Test
	public  void testFeignAllCategories(){
		System.out.println("Getting All categories");
		List<CategoryDto> all = categoryServiceFeign.findAll();
		all.forEach(categoryDto -> System.out.println(categoryDto.getTitle()));
	}

}
