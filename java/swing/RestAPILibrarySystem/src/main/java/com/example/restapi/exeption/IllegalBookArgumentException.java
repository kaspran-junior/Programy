package com.example.restapi.exeption;

public class IllegalBookArgumentException extends RuntimeException{
    public IllegalBookArgumentException(String massage){
        super(massage);
    }
}
