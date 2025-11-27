package com.lms.mongodb;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "videos")
public class VideoMetadata {

    @Id
    private String id;      // MongoDB ID (for GridFS)
    private Integer courseId;     // Links to approved course (SQL)
    private Long courseRequestId; // Links to pending course request (SQL)

    private String title;         // Course title
    private String description;   // Course description
    private String fileId;        // GridFS file ID
}