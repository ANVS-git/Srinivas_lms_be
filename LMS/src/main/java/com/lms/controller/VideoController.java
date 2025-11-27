package com.lms.controller;

import com.lms.mongodb.VideoMetadata;
import com.lms.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.InputStreamResource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class VideoController {

    private final VideoService videoService;

    @PostMapping("/upload/course/{courseId}")
    public ResponseEntity<VideoMetadata> uploadCourseVideo(
            @PathVariable int courseId,
            @RequestParam("file") MultipartFile file,
            @RequestParam String title,
            @RequestParam String description) throws IOException {
        return ResponseEntity.ok(videoService.storeVideoForCourse(file, title, description, courseId));
    }

    @PostMapping("/upload/request/{requestId}")
    public ResponseEntity<VideoMetadata> uploadCourseRequestVideo(
            @PathVariable Long requestId,
            @RequestParam("file") MultipartFile file,
            @RequestParam String title,
            @RequestParam String description) throws IOException {
        return ResponseEntity.ok(videoService.storeVideoForCourseRequest(file, title, description, requestId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<VideoMetadata>> getVideosByCourse(@PathVariable int courseId) {
        return ResponseEntity.ok(videoService.getVideosByCourseId(courseId));
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<List<VideoMetadata>> getVideosByRequest(@PathVariable Long requestId) {
        return ResponseEntity.ok(videoService.getVideosByCourseRequestId(requestId));
    }

    @GetMapping("/stream/{videoMetadataId}")
    public ResponseEntity<InputStreamResource> streamVideo(@PathVariable String videoMetadataId) throws IOException {
        InputStreamResource videoStream = videoService.getVideoStream(videoMetadataId);

        if (videoStream == null) {
            return ResponseEntity.notFound().build();
        }

        // Optional: you can fetch the filename/content type from metadata if needed
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM) // generic binary stream
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + videoMetadataId + "\"")
                .body(videoStream);
    }


}
