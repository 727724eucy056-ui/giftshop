package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Product;

public interface ProductService {
    Product addProduct(Product p);
    List<Product> getAllProducts();
    Product getProductById(int id);
    Product updateProduct(int id, Product p);
    List<Product> getProductsByCategoryName(String name);
    List<Product> getProductByName(String name);
}
