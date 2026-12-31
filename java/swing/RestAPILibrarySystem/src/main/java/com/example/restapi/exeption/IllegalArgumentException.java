package com.example.restapi.exeption;

public class IllegalArgumentException extends RuntimeException{
    public IllegalArgumentException(String massage){
        super(massage);
    }
}
