package com.lms.exceptions;


public class CategoryRequestNotFoundException extends RuntimeException{
    public CategoryRequestNotFoundException(){
        super("Categoryrequest with this id not found!...");
    }
}
