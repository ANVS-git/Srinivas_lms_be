package com.lms.service;

import com.lms.entity.Course;
import com.lms.exceptions.CourseNotFoundException;
import com.lms.exceptions.SubcategoryNotFoundException;
import com.lms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService{
    @Autowired
    CourseRepository courseRepo;

    @Override
    public Course addCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public Course getCourseById(int id) {
        Optional<Course> optional= courseRepo.findById(id);
        if(optional.isEmpty()){
            throw new CourseNotFoundException();
        }
        return optional.get();
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    @Override
    public void deleteCourseById(int id) {
        Optional<Course> optional=courseRepo.findById(id);
        if(optional.isEmpty()){
            throw new CourseNotFoundException();
        }
        courseRepo.deleteById(id);
    }

    @Override
    public List<Course> getAllCoursesBySubcategoryId(int subcategoryId){
        return courseRepo.findBySubcategoryId(subcategoryId);
    }
}
