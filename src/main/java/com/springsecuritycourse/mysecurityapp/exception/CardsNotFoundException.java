package com.springsecuritycourse.mysecurityapp.exception;

public class CardsNotFoundException extends RuntimeException {
    public CardsNotFoundException(String message) {
        super(message);
    }
}
