package com.example.milktea.controller;

import com.example.milktea.entity.Product;
import com.example.milktea.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // USER / STAFF / ADMIN
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // STAFF / ADMIN
    @PostMapping
    public Product createProduct(
            @RequestBody Product product) {

        return service.createProduct(product);
    }

    // STAFF / ADMIN
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
    ) {

        return service.updateProduct(id, product);
    }

    // STAFF / ADMIN
    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id
    ) {

        return service.deleteProduct(id);
    }
}