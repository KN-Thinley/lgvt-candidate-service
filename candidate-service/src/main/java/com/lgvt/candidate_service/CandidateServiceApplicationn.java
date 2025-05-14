package com.lgvt.candidate_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CandidateServiceApplicationn {
	public static void main(String[] args) {
		SpringApplication.run(CandidateServiceApplicationn.class, args);
	}
}