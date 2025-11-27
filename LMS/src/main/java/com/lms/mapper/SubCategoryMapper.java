package com.lms.mapper;

import com.lms.dto.SubcategoryDto;
import com.lms.entity.Subcategory;

public class SubCategoryMapper {

    public static SubcategoryDto toDto(Subcategory entity) {
        SubcategoryDto dto = new SubcategoryDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());

        if (entity.getCategory() != null) {
            dto.setCategoryId(entity.getCategory().getId());
        }

        return dto;
    }

    public static Subcategory toEntity(SubcategoryDto dto) {
        Subcategory subcategory = new Subcategory();
        subcategory.setId(dto.getId());
        subcategory.setName(dto.getName());
        return subcategory;
    }
}
