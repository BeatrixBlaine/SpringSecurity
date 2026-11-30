package com.springsecuritycourse.mysecurityapp.exception;

public class LoansNotFoundException extends RuntimeException {
    public LoansNotFoundException(String message) {
        super(message);
    }
}
