package com.lms.exceptions;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(){
        super("user with this id not found..");
    }
}
