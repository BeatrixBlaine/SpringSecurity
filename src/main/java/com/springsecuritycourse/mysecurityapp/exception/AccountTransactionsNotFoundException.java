package com.springsecuritycourse.mysecurityapp.exception;

public class AccountTransactionsNotFoundException extends RuntimeException {
    public AccountTransactionsNotFoundException(String message) {
        super(message);
    }
}
