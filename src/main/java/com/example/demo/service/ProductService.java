package com.example.demo.service;

import com.example.demo.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();
    void saveProduct(Product product);
    Optional<Product> getProductById(Long id);
    void deleteProduct(Long id);
}
