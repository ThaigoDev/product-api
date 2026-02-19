package com.thai.tech.api_products;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ApiProductsApplication {
	@GetMapping("/hello-world")
	public String helloWold() {
		return "Hello world!";
	}

	public static void main(String[] args) {
		SpringApplication.run(ApiProductsApplication.class, args);
	}

}
