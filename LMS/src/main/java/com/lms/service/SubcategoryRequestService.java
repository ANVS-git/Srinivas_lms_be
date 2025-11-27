package com.lms.service;

import com.lms.entity.SubcategoryRequest;

import java.util.List;

public interface SubcategoryRequestService {
    SubcategoryRequest submitRequest(String subcategoryName, int categoryId, Long userId );
    List<SubcategoryRequest> getALlRequests();
    List<SubcategoryRequest> getAllPendingRequests();
    List<SubcategoryRequest> getPendingRequestsByUser(Long userId);
    SubcategoryRequest updateRequestStatus(Long id,String status);
}
