package com.lms.repository;

import com.lms.entity.CategoryRequest;
import com.lms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRequestRepository extends JpaRepository<CategoryRequest,Long> {
    List<CategoryRequest> findByStatus(CategoryRequest.Status status);
    List<CategoryRequest> findByUserAndStatus(User user, CategoryRequest.Status status);
}
