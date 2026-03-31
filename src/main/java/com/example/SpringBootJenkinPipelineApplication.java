package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootJenkinPipelineApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootJenkinPipelineApplication.class, args);
	}
	
	@GetMapping("/test")
	public String getData() {
		return "Welcome to jenkins";
	}
	

}
