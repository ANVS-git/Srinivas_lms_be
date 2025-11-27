package com.lms.exceptions;


public class SubcategoryRequestNotFoundException extends RuntimeException{
    public SubcategoryRequestNotFoundException(){
        super("SubcategoryRequest with this id not found!...");
    }
}
