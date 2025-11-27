package com.lms.service;

import com.lms.entity.Category;

import java.util.List;

public interface CategoryService {
    Category addCategory(Category category);
    List<Category> getAllCategories();
    Category getCategoryById(int id);
    void deleteCategoryById(int id);
}
