package com.lms.service;

import com.lms.entity.Category;
import com.lms.exceptions.CategoryNotFoundException;
import com.lms.exceptions.SubCategoriesExistInCategoryException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.CategoryRepository;
import com.lms.repository.SubCategoryRepository;
import jdk.jfr.Registered;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
    private final CategoryRepository categoryRepo;
    private final SubCategoryRepository subCategoryRepository;

    @Override
    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(int id) {
        Optional<Category> optional= categoryRepo.findById(id);
        if(optional.isEmpty()){
            throw new CategoryNotFoundException();
        }
        return optional.get();
    }

    @Override
    public void deleteCategoryById(int id) {
          Optional<Category> optional=categoryRepo.findById(id);
          if(optional.isEmpty()){
              throw new UserNotFoundException();
          }
          if(!subCategoryRepository.findByCategoryId(id).isEmpty()){
              throw new SubCategoriesExistInCategoryException();
          }
          categoryRepo.deleteById(id);
    }
}
