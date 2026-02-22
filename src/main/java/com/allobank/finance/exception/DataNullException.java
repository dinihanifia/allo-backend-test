package com.allobank.finance.exception;

public class DataNullException extends RuntimeException{
    public DataNullException(String message) {
        super("Data Cannot Be Null");
    }
}
