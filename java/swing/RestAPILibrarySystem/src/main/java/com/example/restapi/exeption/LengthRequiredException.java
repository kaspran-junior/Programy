package com.example.restapi.exeption;

public class LengthRequiredException extends RuntimeException {
    public LengthRequiredException(String message) {
        super(message);
    }
}
