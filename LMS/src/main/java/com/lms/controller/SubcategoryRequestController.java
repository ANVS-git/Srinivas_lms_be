package com.lms.controller;

import com.lms.dto.SuccessResponse;
import com.lms.entity.SubcategoryRequest;
import com.lms.service.SubcategoryRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subcategoryRequest")
@EnableMethodSecurity
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class SubcategoryRequestController {
    private final SubcategoryRequestService subcategoryRequestService;

    @PostMapping("/submit")
    public ResponseEntity<SuccessResponse<SubcategoryRequest>> submitRequest(@RequestParam String subcategoryName,@RequestParam int categoryId,@RequestParam Long userId){
          SubcategoryRequest request= subcategoryRequestService.submitRequest(subcategoryName,categoryId,userId);
          return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "SubcategoryRequest sent successfully!... from success response",request),HttpStatus.OK);
    }

    @GetMapping("/getAllRequests")
    public ResponseEntity<SuccessResponse<List<SubcategoryRequest>>> getAllRequests(){
        List<SubcategoryRequest> list=subcategoryRequestService.getALlRequests();
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "SubcategoryRequests fetched successfully!... from success response",list),HttpStatus.OK);
    }

    @GetMapping("/getAllPending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<SubcategoryRequest>>> getAllPendingRequests() {
        List<SubcategoryRequest> list = subcategoryRequestService.getAllPendingRequests();
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "All pending subcategory requests fetched successfully!", list),
                HttpStatus.OK
        );
    }

    @GetMapping("/getPendingByUser/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<SuccessResponse<List<SubcategoryRequest>>> getPendingRequestsByUser(@PathVariable Long userId) {
        List<SubcategoryRequest> list = subcategoryRequestService.getPendingRequestsByUser(userId);
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "Pending subcategory requests for user fetched successfully!", list),
                HttpStatus.OK
        );
    }


    @PutMapping("/updateStatus/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<SubcategoryRequest>> updateStatus(@PathVariable Long id, @RequestParam String status){
        SubcategoryRequest request=subcategoryRequestService.updateRequestStatus(id,status);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "SubcategoryRequest updated successfully!... from success response",request),HttpStatus.OK);
    }
}
