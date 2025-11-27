package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.CourseRequest;

import com.lms.entity.Subcategory;
import com.lms.entity.User;
import com.lms.exceptions.SubcategoryNotFoundException;
import com.lms.mongodb.VideoMetadata;
import com.lms.repository.CourseRepository;
import com.lms.repository.CourseRequestRepository;
import com.lms.repository.SubCategoryRepository;
import com.lms.repository.VideoMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseRequestServiceImpl implements CourseRequestService{
    private final CourseRequestRepository courseRequestRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final CourseRepository courseRepo;
    private final NotificationService notificationService;
    private final VideoService videoService;
    private final VideoMetadataRepository videoMetadataRepository;

    @Override
    public CourseRequest submitCourseRequest(String title, String description, String trainerName, MultipartFile file, int subcategoryId, User user)throws IOException {
        Optional<Subcategory> subcategoryOptional=subCategoryRepository.findById(subcategoryId);
        if(subcategoryOptional.isEmpty()){
            throw new SubcategoryNotFoundException();
        }


        CourseRequest request=new CourseRequest();
        request.setTitle(title);
        request.setDescription(description);
        request.setTrainerName(trainerName);
        request.setSubcategory(subcategoryOptional.get());
        request.setUser(user);
        request.setStatus(CourseRequest.Status.PENDING);
        CourseRequest savedRequest=courseRequestRepository.save(request);

        videoService.storeVideoForCourseRequest(file, title, description, savedRequest.getId());
        return savedRequest;
    }

    @Override
    public List<CourseRequest> getAllPendingRequests() {
        return courseRequestRepository.findByStatus(CourseRequest.Status.PENDING);
    }

    @Override
    public List<CourseRequest> getPendingRequestsByUser(Long userId) {
        return courseRequestRepository.findAll().stream()
                .filter(request -> request.getUser() != null &&
                        request.getUser().getId().equals(userId) &&
                        "PENDING".equalsIgnoreCase(String.valueOf(request.getStatus())))
                .collect(Collectors.toList());
    }

    @Override
    public void updateCourseRequestStatus(Long requestId, String status) {
        CourseRequest request = courseRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Convert string to enum
        CourseRequest.Status newStatus;
        try {
            newStatus = CourseRequest.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status. Must be PENDING, APPROVED, or REJECTED");
        }

        request.setStatus(newStatus);
        courseRequestRepository.save(request);

        if (newStatus == CourseRequest.Status.APPROVED) {
            Course course = new Course();
            course.setTitle(request.getTitle());
            course.setDescription(request.getDescription());
            course.setTrainerName(request.getTrainerName());
            course.setSubcategory(request.getSubcategory());
            courseRepo.save(course);

            // Update MongoDB videos to link to Course ID instead of CourseRequest ID
            List<VideoMetadata> videos = videoService.getVideosByCourseRequestId(request.getId());
            for (VideoMetadata video : videos) {
                video.setCourseId(course.getCourseId());
                video.setCourseRequestId(null); // remove reference to request
                videoMetadataRepository.save(video);
            }

            notificationService.sendNotification(
                    request.getUser().getId(),
                    " Course Request Approved for Course: " + request.getTitle()
            );

        } else if (newStatus == CourseRequest.Status.REJECTED) {
            // Delete associated video(s) from MongoDB
            List<VideoMetadata> videos = videoService.getVideosByCourseRequestId(request.getId());
            for (VideoMetadata video : videos) {
                videoService.deleteVideo(video.getId());
            }

            notificationService.sendNotification(
                    request.getUser().getId(),
                    " Course Request Rejected for Course: " + request.getTitle() +
                            " — Reason: Not meeting the required criteria."
            );
        }
    }

}
