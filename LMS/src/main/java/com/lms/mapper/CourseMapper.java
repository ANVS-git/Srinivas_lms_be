package com.lms.mapper;

import com.lms.dto.CourseDto;
import com.lms.entity.Course;

public class CourseMapper {
    public static Course toEntity(CourseDto dto){
        Course course=new Course();
        course.setCourseId(dto.getId());
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setTrainerName(dto.getTrainerName());
        return course;
    }

    public static CourseDto toCourseDto(Course course){
        CourseDto dto=new CourseDto();
        dto.setId(course.getCourseId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setTrainerName(course.getTrainerName());
        if (course.getSubcategory() != null) {
            dto.setSubcategoryId(course.getSubcategory().getId());
        }
        return dto;
    }
}
