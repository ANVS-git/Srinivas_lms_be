package com.lms.exceptions;

public class SubcategoryNotFoundException extends RuntimeException {
    public SubcategoryNotFoundException(){
        super("Sub category not found!..");
    }
}
