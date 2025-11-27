package com.lms.mapper;

import com.lms.dto.CategoryDto;
import com.lms.entity.Category;

public class CategoryMapper {
    public static Category toEntity(CategoryDto dto){
        Category category=new Category();
        category.setName(dto.getName());
        category.setId(dto.getId());
        return category;
    }

    public static CategoryDto toCategoryDto(Category category){
        CategoryDto dto=new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
}
