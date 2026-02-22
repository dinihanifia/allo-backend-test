package com.allobank.finance.exception;

public class InvalidResourceException extends RuntimeException{
    public InvalidResourceException(String message) {
        super("Invalid Resource Type :"+message);
    }
}
