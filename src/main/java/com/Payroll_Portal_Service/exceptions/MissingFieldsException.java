package com.Payroll_Portal_Service.exceptions;

public class MissingFieldsException extends RuntimeException{

    public MissingFieldsException(String message) {
        super(message);
    }
}
