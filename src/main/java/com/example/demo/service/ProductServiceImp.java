package com.example.demo.service;

import com.example.demo.Entities.Product;
import com.example.demo.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    private static final int LOW_STOCK_THRESHOLD = 10;

    public ProductServiceImp(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Product> findLowStockProducts() {
        return productRepository.findByQuantityLessThanEqual(LOW_STOCK_THRESHOLD);
    }

    @Override
    public Product addStock(Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La quantité à ajouter doit être positive");
        }
    Product product = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("La produit n'existe pas" + productId));

        int newQuantity = product.getQuantity() + quantity;
        product.setQuantity(newQuantity);

        return productRepository.save(product);
    }

    @Override
    public Product removeStock(Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La quantité à retirer doit être positive");
        }

        Product product = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("La produit n'existe pas" + productId));
        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Stock insuffisant. Disponible: " + product.getQuantity() +
                            ", Demandé: " + quantity
            );
        }
        int newQuantity = product.getQuantity() - quantity;
        product.setQuantity(newQuantity);

        return productRepository.save(product);
    }
}
