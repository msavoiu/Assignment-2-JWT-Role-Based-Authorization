package com.example.exception;

import org.springframework.http.HttpStatus;

public class BookServiceException extends RuntimeException {
    private final HttpStatus status;

    public BookServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
