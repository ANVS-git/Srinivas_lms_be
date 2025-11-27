package com.lms.dto;


import lombok.Data;

@Data
public class CourseDto {
    private int id;
    private String title;
    private String description;
    private String trainerName;
    private int subcategoryId;
}

