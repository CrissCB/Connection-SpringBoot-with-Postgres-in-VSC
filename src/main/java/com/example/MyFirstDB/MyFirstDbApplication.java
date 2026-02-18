package com.example.MyFirstDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@SpringBootApplication
public class MyFirstDbApplication {

	@RequestMapping("/")
	String home(){
		return "Hello Word! Spring Boot 4.0 is here";
	}
	
	public static void main(String[] args) {
		SpringApplication.run(MyFirstDbApplication.class, args);
	}

}
