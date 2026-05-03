package com.project.weathertemperatureservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(CityNotFound.class)
    public ResponseEntity<String> errorCityNotFound(CityNotFound e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> errorGeneralException(Exception e) {
        return new ResponseEntity<>("An unexpected error occurred: "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
