package com.example.demo.repositories;

import com.example.demo.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface  ProductRepository extends JpaRepository<Product,Long> {
List<Product> findByNameContainingIgnoreCase(String name);
List<Product>findByQuantityLessThanEqual(Integer maxQuantity);
}
