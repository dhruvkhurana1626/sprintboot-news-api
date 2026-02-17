package com.example.NewsApp.exception;

public class ExternalServiceUnavailableException extends RuntimeException {
    public ExternalServiceUnavailableException(String ecommerceServerIsNotRunning) {
        super(ecommerceServerIsNotRunning);
    }
}
