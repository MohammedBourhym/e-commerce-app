package com.example.inventory_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.inventory_service.model.Product;
import com.example.inventory_service.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

   public static void main(String[] args) {
	   SpringApplication.run(InventoryServiceApplication.class, args);
   }

   @Bean
   public CommandLineRunner dataLoader(ProductService productService) {
	   return args -> {
		   productService.saveProduct(Product.builder().id("P1").name("Laptop").price(1200.0).quantity(10).build());
		   productService.saveProduct(Product.builder().id("P2").name("Smartphone").price(800.0).quantity(25).build());
		   productService.saveProduct(Product.builder().id("P3").name("Headphones").price(150.0).quantity(50).build());
	   };
   }

}
