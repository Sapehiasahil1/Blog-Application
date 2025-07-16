package com.example.BlogApplicationProject.exception.custom;

public class DuplicateCredentialException extends RuntimeException{

    public DuplicateCredentialException(String message) {
        super(message);
    }
}
