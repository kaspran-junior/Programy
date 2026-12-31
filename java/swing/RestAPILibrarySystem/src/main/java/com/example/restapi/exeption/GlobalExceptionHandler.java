package com.example.restapi.exeption;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<?> handleBookNotFound(ObjectNotFoundException e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalObjectArgumentException.class)
    public ResponseEntity<?> handleIllegalArgument(IllegalObjectArgumentException e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(LengthRequiredException.class)
    public ResponseEntity<?> handleLengthRequired(LengthRequiredException e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.LENGTH_REQUIRED);
    }
}
