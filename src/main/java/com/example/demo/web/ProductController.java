package com.example.demo.web;

import com.example.demo.Entities.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {




        @Autowired
        private final ProductService productService;
        public ProductController(ProductService productService) {
            this.productService = productService;
        }

        // exemple de méthode
        @GetMapping
        public ResponseEntity<List<Product>> getAllProducts() {
            try {
                List<Product> products = productService.findAll();
                return ResponseEntity.ok(products);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }

        @GetMapping("/{id}")
        public ResponseEntity<?> getProductById(@PathVariable Long id) {
            try {
                return productService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }

        @GetMapping("/search")
        public ResponseEntity<?> searchProductByName(@RequestParam String name) {
            try {
                List<Product> products = productService.findByNameContaining(name);
                return ResponseEntity.ok(products);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }

        @GetMapping("/stock/low")
        public ResponseEntity<List<Product>> getLowStockProducts() {
            try {
                List<Product> products = productService.findLowStockProducts();
                return ResponseEntity.ok(products);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }
    @PatchMapping("/{id}/remove-stock")
    public ResponseEntity<?> removeStock(@PathVariable Long id, @RequestParam Integer quantity) {
        try {
            Product updatedProduct = productService.removeStock(id, quantity);
            return ResponseEntity.ok(updatedProduct);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur lors" + "du retrait de stock");
        }
    }
    @PatchMapping("/{id}/add-stock")
    public ResponseEntity<?> addStock(@PathVariable Long id, @RequestParam Integer quantity) {
        try {
            Product updatedProduct = productService.addStock(id, quantity);
            return ResponseEntity.ok(updatedProduct);
        } catch (IllegalArgumentException e)  {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e)  {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e)  {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'ajout de stock");
        }
    }

    }


