package com.lms.controller;

import com.lms.dto.SuccessResponse;
import com.lms.entity.CategoryRequest;
import com.lms.service.CategoryRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoryRequest")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class CategoryRequestController {
    private final CategoryRequestService categoryRequestService;

    @PostMapping("/submit")
    public ResponseEntity<SuccessResponse<CategoryRequest>> submitRequest(@RequestParam String categoryName,@RequestParam Long userId){
        CategoryRequest request=categoryRequestService.submitRequest(categoryName,userId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Category request submitted successfully!.. from success response",request),HttpStatus.OK);
    }

    @GetMapping("/getAllRequests")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<CategoryRequest>>> getAllRequests(){
        List<CategoryRequest> list=categoryRequestService.getAllRequests();
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Category Requests fetched successfully!... from success response",list),HttpStatus.OK);
    }


    @PutMapping("/updateStatus/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<CategoryRequest>> updateRequestStatus(@PathVariable Long id,@RequestParam String status){
        CategoryRequest request=categoryRequestService.updateRequestStatus(id,status);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Category request updated successfully!.. from success response",request),HttpStatus.OK);
    }

    @GetMapping("/getAllPending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<CategoryRequest>>> getAllPendingRequests() {
        List<CategoryRequest> pendingRequests = categoryRequestService.getAllPendingRequests();
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "Pending category requests fetched successfully!", pendingRequests),
                HttpStatus.OK
        );
    }

    @GetMapping("/getPendingByUser/{userId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<SuccessResponse<List<CategoryRequest>>> getPendingRequestsByUser(@PathVariable Long userId) {
        List<CategoryRequest> userPendingRequests = categoryRequestService.getPendingRequestsByUser(userId);
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "User's pending category requests fetched successfully!", userPendingRequests),
                HttpStatus.OK
        );
    }


}
