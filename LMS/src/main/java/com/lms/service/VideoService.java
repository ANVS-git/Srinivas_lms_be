package com.lms.service;

import com.lms.mongodb.VideoMetadata;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface VideoService {
    VideoMetadata storeVideoForCourse(MultipartFile file, String title, String description,int courseid)throws IOException;
    VideoMetadata storeVideoForCourseRequest(MultipartFile file, String title, String description,Long courseRequestId)throws IOException;
    InputStreamResource getVideoStream(String videoMetadataId) throws IOException;
    void deleteVideo(String metadataId);
    List<VideoMetadata> getVideosByCourseId(int courseId);
    List<VideoMetadata> getVideosByCourseRequestId(Long courseRequestId);
}
