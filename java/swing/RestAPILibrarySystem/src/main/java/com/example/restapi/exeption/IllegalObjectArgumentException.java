package com.example.restapi.exeption;

public class IllegalObjectArgumentException extends RuntimeException{
    public IllegalObjectArgumentException(String massage){
        super(massage);
    }
}
