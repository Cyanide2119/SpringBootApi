package com.example.myapi.service;

import com.example.myapi.model.Product;
import com.example.myapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.UUID; // Tool to generate random IDs

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
        // Business Logic: Give the product a random unique ID if it doesn't have one
        if (product.getId() == null) {
            product.setId(UUID.randomUUID().toString());
        }
        productRepository.save(product);
        return product;
    }

    public Product getProduct(String id) {

        return productRepository.get(id);
    }
}