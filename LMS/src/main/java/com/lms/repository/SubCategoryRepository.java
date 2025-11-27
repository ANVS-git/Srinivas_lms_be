package com.lms.repository;

import com.lms.entity.Subcategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<Subcategory,Integer> {
    List<Subcategory> findByCategoryId(int categoryId);
}
