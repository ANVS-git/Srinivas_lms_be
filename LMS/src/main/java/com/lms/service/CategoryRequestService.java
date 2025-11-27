package com.lms.service;

import com.lms.entity.CategoryRequest;

import java.util.List;

public interface CategoryRequestService {
    CategoryRequest submitRequest(String categoryName,Long userId );
    List<CategoryRequest> getAllRequests();
    List<CategoryRequest> getAllPendingRequests();
    List<CategoryRequest> getPendingRequestsByUser(Long userId);
    CategoryRequest updateRequestStatus(Long id, String status);
}
