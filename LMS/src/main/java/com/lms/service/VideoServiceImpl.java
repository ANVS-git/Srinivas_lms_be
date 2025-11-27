package com.lms.service;

import com.lms.mongodb.VideoMetadata;
import com.lms.repository.VideoMetadataRepository;
import com.mongodb.client.gridfs.model.GridFSFile;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Service
@RequiredArgsConstructor
public class VideoServiceImpl implements VideoService{
    private final GridFsTemplate gridFsTemplate;
    private final VideoMetadataRepository videoMetadataRepository;

    @Override
    public VideoMetadata storeVideoForCourse(MultipartFile file, String title, String description,int courseId) throws IOException {
        ObjectId fileId=gridFsTemplate.store(file.getInputStream(),file.getOriginalFilename(),file.getContentType());

        VideoMetadata metadata=new VideoMetadata();
        metadata.setCourseId(courseId);
        metadata.setTitle(title);
        metadata.setDescription(description);
        metadata.setFileId(fileId.toString());

        return videoMetadataRepository.save(metadata);
    }

    @Override
    public VideoMetadata storeVideoForCourseRequest(MultipartFile file, String title, String description, Long courseRequestId) throws IOException {
        ObjectId fileId = gridFsTemplate.store(file.getInputStream(), file.getOriginalFilename(), file.getContentType());

        VideoMetadata metadata = new VideoMetadata();
        metadata.setCourseRequestId(courseRequestId);
        metadata.setTitle(title);
        metadata.setDescription(description);
        metadata.setFileId(fileId.toString());

        return videoMetadataRepository.save(metadata);
    }

    @Override
    public InputStreamResource getVideoStream(String videoMetadataId) throws IOException {
        var metadata = videoMetadataRepository.findById(videoMetadataId).orElse(null);
        if (metadata == null) {
            return null;
        }

        GridFSFile gridFSFile = gridFsTemplate.findOne(
                new org.springframework.data.mongodb.core.query.Query(
                        org.springframework.data.mongodb.core.query.Criteria.where("_id").is(metadata.getFileId())
                )
        );

        if (gridFSFile == null) {
            return null;
        }

        GridFsResource resource = gridFsTemplate.getResource(gridFSFile);
        return new InputStreamResource(resource.getInputStream());
    }


    @Override
    public void deleteVideo(String metadataId) {
        VideoMetadata metadata = videoMetadataRepository.findById(metadataId).orElse(null);
        if (metadata != null) {
            gridFsTemplate.delete(query(where("_id").is(new ObjectId(metadata.getFileId()))));
            videoMetadataRepository.deleteById(metadataId);
        }
    }

    @Override
    public List<VideoMetadata> getVideosByCourseId(int courseId) {
        return videoMetadataRepository.findByCourseId(courseId);
    }

    @Override
    public List<VideoMetadata> getVideosByCourseRequestId(Long courseRequestId) {
        return videoMetadataRepository.findByCourseRequestId(courseRequestId);
    }
}
