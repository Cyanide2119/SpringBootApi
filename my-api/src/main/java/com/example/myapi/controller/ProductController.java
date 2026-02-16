package com.example.myapi.controller;

import com.example.myapi.model.Product;
import com.example.myapi.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products") // All URLs will start with /products
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // CREATE: POST http://localhost:8080/products
    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    // READ: GET http://localhost:8080/products/{id}
    @GetMapping("/{id}")
    public Product get(@PathVariable String id) {
        return productService.getProduct(id);
    }
} 