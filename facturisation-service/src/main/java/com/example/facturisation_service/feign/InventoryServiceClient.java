package com.example.facturisation_service.feign;

import com.example.facturisation_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface InventoryServiceClient {
    @GetMapping("/api/products/{id}")
    Product getProductById(@PathVariable("id") String id);
}
