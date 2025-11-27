package com.lms.exceptions;

public class UserAlreadyEnrolledException extends RuntimeException{
    public UserAlreadyEnrolledException(){
        super("User already enrolled in this course!");
    }
}
