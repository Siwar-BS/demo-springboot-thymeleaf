package com.example.demo.service;


import com.example.demo.Entities.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<com.example.demo.Entities.Product> findAll();
    Optional<Product> findById(Long id);
    List<Product> findByNameContaining(String name);
    List<Product> findLowStockProducts();
    Product addStock(Long productId, Integer quantity);
    Product removeStock(Long productId, Integer quantity);
}
