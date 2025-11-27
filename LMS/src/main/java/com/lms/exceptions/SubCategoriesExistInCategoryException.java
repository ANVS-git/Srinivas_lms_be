package com.lms.exceptions;

public class SubCategoriesExistInCategoryException extends RuntimeException{
    public SubCategoriesExistInCategoryException(){
        super("There are Subcategories in this category so it cant be deleted!...");
    }
}
