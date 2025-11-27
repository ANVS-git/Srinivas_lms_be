package com.lms.controller;

import com.lms.dto.SuccessResponse;
import com.lms.entity.CourseRequest;
import com.lms.entity.Subcategory;
import com.lms.entity.User;
import com.lms.service.CourseRequestService;
import com.lms.service.SubcategoryService;
import com.lms.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/courseRequests")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class CourseRequestController {

    private final CourseRequestService courseRequestService;
    private final UserService userService;
    private final SubcategoryService subcategoryService;

    @PostMapping("/submit")
    public ResponseEntity<SuccessResponse<CourseRequest>> submitRequest(@RequestParam("title") String title,
                                                                        @RequestParam("description") String description,
                                                                        @RequestParam("trainerName") String trainerName,
                                                                        @RequestParam("subcategoryId") int subcategoryId,
                                                                        @RequestParam("userId") Long userId,
                                                                        @RequestParam("file") MultipartFile file) throws IOException{
        System.out.println("File name: " + file.getOriginalFilename());
        System.out.println("Received request for /submit");
        System.out.println("Title: " + title + ", Description: " + description + ", SubcategoryId: " + subcategoryId + ", UserId: " + userId);
        System.out.println("File: " + (file != null ? file.getOriginalFilename() : "No file received"));

        User user = userService.getUserById(userId);
        Subcategory subcategory = subcategoryService.getSubcategoryById(subcategoryId);

        CourseRequest savedRequest = courseRequestService.submitCourseRequest(
                title, description, trainerName, file, subcategoryId, user
        );

        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(),"Course request submitted successfully!.... from success response",savedRequest),HttpStatus.OK);
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<CourseRequest>>> getPendingRequests() {
        List<CourseRequest> list=courseRequestService.getAllPendingRequests();
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Pending requests fetched successfully!..",list),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<SuccessResponse<List<CourseRequest>>> getPendingRequestsByUser(@PathVariable Long userId){
        List<CourseRequest> list=courseRequestService.getPendingRequestsByUser(userId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(),"User pending course requests fetched successfully!.... from success response",list),HttpStatus.OK);
    }

    @PutMapping("/updateStatus")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<String>> updateCourseRequestStatus(@RequestParam Long requestId,
                                                            @RequestParam String status) {
        courseRequestService.updateCourseRequestStatus(requestId, status);
        return new ResponseEntity<>(new SuccessResponse<String>(HttpStatus.OK.value(),"Course request updated successfully!... from success response","Course request status updated to " + status ),HttpStatus.OK);
    }
}