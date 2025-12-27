package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import org.springframework.data.domain.Page;
import java.util.List;

public interface CategoryService {

    Category addCategory(Category c);

    List<Category> getAllCategories();

    Category getCategoryById(int id);

    Category updateCategory(int id, Category c);

    Page<Category> getCategoriesPaged(int page, int size);

    void deleteCategory(int id);
}
