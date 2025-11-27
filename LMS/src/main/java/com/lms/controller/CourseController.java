package com.lms.controller;
import com.lms.dto.CourseDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.Category;
import com.lms.entity.Course;
import com.lms.entity.Subcategory;
import com.lms.mapper.CourseMapper;
import com.lms.service.CategoryService;
import com.lms.service.CourseService;
import com.lms.service.SubcategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.lms.mapper.CourseMapper.toCourseDto;

@RestController
@RequestMapping("/courses")
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class CourseController {
    @Autowired
    private CourseService courseService;

    @Autowired
    private SubcategoryService subcategoryService;


    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("/addCourse")
    public ResponseEntity<SuccessResponse<CourseDto>> addCourse(@Valid @RequestBody CourseDto dto){
        Course course= CourseMapper.toEntity(dto);
        //we are converting dto into entity and giving to the service layer .
        //Again it is giving back entity and we are converting it into dto again
        Subcategory subcategory = subcategoryService.getSubcategoryById(dto.getSubcategoryId());
        course.setSubcategory(subcategory);

        Course saved=courseService.addCourse(course);
        CourseDto finalDto=toCourseDto(saved);
        return new ResponseEntity<>(new SuccessResponse<CourseDto>(HttpStatus.CREATED.value(),"Course added successfully!.. from success response",finalDto),HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/getById/{id}")
    public ResponseEntity<SuccessResponse<CourseDto>> getCourseById(@PathVariable int id){
        Course course=courseService.getCourseById(id);
        CourseDto finalDto=toCourseDto(course);
        return new ResponseEntity<>(new SuccessResponse<CourseDto>(HttpStatus.OK.value(),"Course found!...from success response",finalDto),HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/getAllCourses")
    public ResponseEntity<SuccessResponse<List<CourseDto>>> getAllCourses(){
        List<Course> courses=courseService.getAllCourses();
        List<CourseDto> finalDtoList=courses.stream()
                .map(CourseMapper::toCourseDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(new SuccessResponse<List<CourseDto>>(HttpStatus.OK.value(), "Courses fetched successfully!...from success response",finalDtoList),HttpStatus.OK);
    }

    @GetMapping("/getBySubcategory/{subcategoryId}")
    public ResponseEntity<SuccessResponse<List<CourseDto>>> getBySubcategory(@PathVariable int subcategoryId) {
        List<Course> courses = courseService.getAllCoursesBySubcategoryId(subcategoryId);
        List<CourseDto> dtoList = courses.stream()
                .map(CourseMapper::toCourseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new SuccessResponse<>(HttpStatus.OK.value(), "Courses fetched successfully", dtoList));
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<SuccessResponse<String>> deleteCourseById(@PathVariable int id){
        courseService.deleteCourseById(id);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(),"Deleted Successfully!... from success response","Course deleted with id: "+id),HttpStatus.OK);
    }


}
