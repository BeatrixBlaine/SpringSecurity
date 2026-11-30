package com.springsecuritycourse.mysecurityapp.exception;

public class ActiveNoticesNotFoundException extends RuntimeException {
    public ActiveNoticesNotFoundException(String message) {
        super(message);
    }
}
