package com.lms.service;

import com.lms.entity.Course;

import java.util.List;

public interface CourseService {
    Course addCourse(Course course);
    Course getCourseById(int id);
    List<Course> getAllCourses();
    void deleteCourseById(int id);

    List<Course> getAllCoursesBySubcategoryId(int subcategoryId);

}
