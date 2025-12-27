package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo repo;

    @Override
    public Category addCategory(Category c) {
        return repo.save(c);
    }

    @Override
    public List<Category> getAllCategories() {
        return repo.findAll();
    }

    @Override
    public Category getCategoryById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Category updateCategory(int id, Category c) {
        c.setCategoryId(id);
        return repo.save(c);
    }

    @Override
    public Page<Category> getCategoriesPaged(int page, int size) {
        return repo.findAll(
                PageRequest.of(page, size, Sort.by("categoryId"))
        );
    }

    @Override
    public void deleteCategory(int id) {
        repo.deleteById(id);
    }
}
