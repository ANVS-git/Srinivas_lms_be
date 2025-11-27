package com.lms.repository;

import com.lms.entity.SubcategoryRequest;
import com.lms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubcategoryRequestRepository extends JpaRepository<SubcategoryRequest,Long> {
    List<SubcategoryRequest> findByStatus(SubcategoryRequest.Status status);
    List<SubcategoryRequest> findByUserAndStatus(User user, SubcategoryRequest.Status status);
}
