package com.lms.service;

import com.lms.entity.CourseRequest;
import com.lms.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CourseRequestService {
    CourseRequest submitCourseRequest(String title,String description, String trainerName,MultipartFile file, int subcategoryId, User user)throws IOException;
    List<CourseRequest> getAllPendingRequests();
    List<CourseRequest> getPendingRequestsByUser(Long userId);
    void updateCourseRequestStatus(Long requestId, String status);
}
