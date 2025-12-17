package com.example.facturisation_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FacturisationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FacturisationServiceApplication.class, args);
	}

}
