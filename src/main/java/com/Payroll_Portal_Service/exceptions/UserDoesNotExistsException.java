package com.Payroll_Portal_Service.exceptions;

public class UserDoesNotExistsException extends RuntimeException{

    public UserDoesNotExistsException(String message) {
        super(message);
    }
}
