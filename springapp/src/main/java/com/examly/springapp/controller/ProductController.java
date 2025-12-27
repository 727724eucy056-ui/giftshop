package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product p) {
        return new ResponseEntity<>(service.addProduct(p), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Product>> all() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable int id) {
        Product p = service.getProductById(id);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable int id,@RequestBody Product p) {
        return ResponseEntity.ok(service.updateProduct(id, p));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<Product>> byCategory(@PathVariable String name) {
        return ResponseEntity.ok(service.getProductsByCategoryName(name));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> byName(@PathVariable String name) {
        List<Product> list = service.getProductByName(name);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No products found with name: " + name);
        }
        return ResponseEntity.ok(list);
    }
}
