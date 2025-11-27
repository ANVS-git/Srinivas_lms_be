package com.lms.exceptions;

import com.lms.dto.ErrorResponse;
import com.lms.entity.Course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
        ErrorResponse err=new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
        return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PasswordIncorrectException.class)
    public ResponseEntity<ErrorResponse> handlePasswordIncorrect(PasswordIncorrectException ex){
        ErrorResponse err=new ErrorResponse(HttpStatus.UNAUTHORIZED.value(),ex.getMessage());
        return new ResponseEntity<>(err,HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCourseNotFound(CourseNotFoundException ex){
        ErrorResponse err=new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
        return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(SubcategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSubcategoryNotFound(SubcategoryNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(), "subcategory not found!..from global exception handler"), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFound(CategoryNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(), "Category not found!..from global exception handler"), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleEmailAlreadyExists(UserAlreadyExistsException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.CONFLICT.value(), "Username Already Exists!... from exception handler"),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserAlreadyEnrolledException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyEnrolled(UserAlreadyEnrolledException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "User already enrolled in this course!..."),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EnrollmentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEnrollmentNotFound(EnrollmentNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(), "Enrollment not found!...from exception handler"),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SubCategoriesExistInCategoryException.class)
    public ResponseEntity<ErrorResponse> handleSubcategoriesExistInCategory(SubCategoriesExistInCategoryException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Subcategories Exist in this category, It cant be deleted!..."),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CoursesExistInSubcategoryException.class)
    public ResponseEntity<ErrorResponse> handleCoursesExistInSubcategory(CoursesExistInSubcategoryException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Courses Exist in this Subcategory, It cant be deleted!..."),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SubcategoryRequestNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSubcategoryRequestNotFound(SubcategoryRequestNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(), "SubcategoryRequest Not Found with this id!...from exception handler"),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CategoryRequestNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryRequestNotFound(CategoryRequestNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(), "CategoryRequest Not Found with this id!...from exception handler"),HttpStatus.NOT_FOUND);
    }
}
