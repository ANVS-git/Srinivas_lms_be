package com.lms.exceptions;

public class CoursesExistInSubcategoryException extends RuntimeException{
    public CoursesExistInSubcategoryException(){
        super("There are courses in this subcategory, so you cant delete this subcategory!...");
    }
}
