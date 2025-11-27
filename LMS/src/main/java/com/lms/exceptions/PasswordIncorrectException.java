package com.lms.exceptions;

public class PasswordIncorrectException extends RuntimeException {
    public PasswordIncorrectException(){
        super("password incorrect..");
    }
}
