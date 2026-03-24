package com.se.elastic_search_demo;

import com.se.elastic_search_demo.service.TeacherService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ElasticSearchDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElasticSearchDemoApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(TeacherService teacherService) {
		return args -> {
			teacherService.importFromJson("data/teachers.json");
		};
	}

	@Bean
	public ObjectMapper objectMapper() {
		return new ObjectMapper();
	}

}
