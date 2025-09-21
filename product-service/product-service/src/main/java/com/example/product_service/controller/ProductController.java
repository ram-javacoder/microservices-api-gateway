package com.example.product_service.controller;

import com.example.product_service.entity.Product;
import com.example.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        System.out.println("Product name: " +product.getName()+ " Price: " +product.getPrice());
        return productRepository.save(product);
    }

    @GetMapping
    public List<Product> fetchProducts() {

        return productRepository.findAll();
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProduct(@PathVariable Long productId) {
        Product getProductId = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Cannot find product with this Id: " + productId));

        return ResponseEntity.ok(getProductId);

    }

}
