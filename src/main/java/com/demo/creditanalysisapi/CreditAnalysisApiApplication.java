package com.demo.creditanalysisapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class CreditAnalysisApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CreditAnalysisApiApplication.class, args);
	}
}