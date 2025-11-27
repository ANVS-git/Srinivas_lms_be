package com.lms.service;

import com.lms.entity.Subcategory;

import java.util.List;

public interface SubcategoryService {
    Subcategory getSubcategoryById(int id);

    List<Subcategory> getAllSubcategories();

    Subcategory addSubcategory(Subcategory subcategory);

    List<Subcategory> getAllSubcategoriesByCategoryId(int categoryId);

    void deleteSubcategoryById(int id);
}