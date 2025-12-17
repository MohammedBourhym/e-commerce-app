package com.example.inventory_service.service;

import com.example.inventory_service.model.Product;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProductService {
    private final Map<String, Product> productStore = new HashMap<>();

    public List<Product> getAllProducts() {
        return new ArrayList<>(productStore.values());
    }

    public Optional<Product> getProductById(String id) {
        return Optional.ofNullable(productStore.get(id));
    }

    public Product saveProduct(Product product) {
        productStore.put(product.getId(), product);
        return product;
    }

    public void deleteProduct(String id) {
        productStore.remove(id);
    }
}
