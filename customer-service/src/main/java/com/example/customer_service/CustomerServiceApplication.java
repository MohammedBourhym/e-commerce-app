package com.example.customer_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.customer_service.model.Customer;
import com.example.customer_service.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

   public static void main(String[] args) {
	   SpringApplication.run(CustomerServiceApplication.class, args);
   }

   @Bean
   public CommandLineRunner dataLoader(CustomerService customerService) {
	   return args -> {
		   customerService.createCustomer(new Customer(null, "Alice", "Dupont", "alice.dupont@email.com"));
		   customerService.createCustomer(new Customer(null, "Bob", "Martin", "bob.martin@email.com"));
		   customerService.createCustomer(new Customer(null, "Chloé", "Durand", "chloe.durand@email.com"));
	   };
   }

}
