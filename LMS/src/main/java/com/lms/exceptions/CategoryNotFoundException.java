package com.lms.exceptions;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(){
        super("Category is not found!...from exception");
    }
}
