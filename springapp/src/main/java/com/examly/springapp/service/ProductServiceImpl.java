package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo repo;

    @Override
    public Product addProduct(Product p) {
        return repo.save(p);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Product updateProduct(int id, Product p) {
        p.setProductId(id);
        return repo.save(p);
    }

    @Override
    public List<Product> getProductsByCategoryName(String name) {
        return repo.findProductsByCategoryName(name);
    }

    @Override
    public List<Product> getProductByName(String name) {
        return repo.findByProductName(name);
    }
}
