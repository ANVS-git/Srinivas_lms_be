package com.lms.exceptions;

public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException(){
        super("User with this username already exists!... from exception");
    }
}
