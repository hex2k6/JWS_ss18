package com.example.milktea.service;

import com.example.milktea.entity.Product;
import com.example.milktea.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    // GET ALL
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // CREATE
    public Product createProduct(Product product) {
        return repository.save(product);
    }

    // UPDATE
    public Product updateProduct(
            Long id,
            Product updatedProduct
    ) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found"));

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setSize(updatedProduct.getSize());
        product.setToppings(updatedProduct.getToppings());

        return repository.save(product);
    }

    // DELETE
    public String deleteProduct(Long id) {

        repository.deleteById(id);

        return "Delete success";
    }
}