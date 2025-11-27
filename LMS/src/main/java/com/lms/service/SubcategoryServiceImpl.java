package com.lms.service;

import com.lms.entity.Subcategory;
import com.lms.exceptions.CoursesExistInSubcategoryException;
import com.lms.exceptions.SubcategoryNotFoundException;
import com.lms.repository.CourseRepository;
import com.lms.repository.SubCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubcategoryServiceImpl implements SubcategoryService{

    private final SubCategoryRepository subcategoryRepo;
    private final CourseRepository courseRepository;

    @Override
    public Subcategory getSubcategoryById(int id) {
        Optional<Subcategory> optional=subcategoryRepo.findById(id);
        if(optional.isEmpty()){
            throw new SubcategoryNotFoundException();
        }
        return optional.get();
    }

    @Override
    public List<Subcategory> getAllSubcategories() {
        return subcategoryRepo.findAll();
    }

    @Override
    public Subcategory addSubcategory(Subcategory subcategory) {
        return subcategoryRepo.save(subcategory);
    }

    @Override
    public List<Subcategory> getAllSubcategoriesByCategoryId(int categoryId){
        return subcategoryRepo.findByCategoryId(categoryId);
    }

    @Override
    public void deleteSubcategoryById(int id) {
        Optional<Subcategory> optional=subcategoryRepo.findById(id);
        if(optional.isEmpty()){
            throw new SubcategoryNotFoundException();
        }
        if(!courseRepository.findBySubcategoryId(id).isEmpty()){
            throw new CoursesExistInSubcategoryException();
        }
        subcategoryRepo.deleteById(id);
    }

}
