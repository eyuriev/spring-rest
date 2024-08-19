package org.example.spring.rest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<SrException.IncorrectData> handleException(SrException exception) {
        return new ResponseEntity<>(new SrException.IncorrectData(exception.getMessage()),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<SrException.IncorrectData> handleException(Exception exception) {
        return new ResponseEntity<>(new SrException.IncorrectData(exception.getMessage()),
                HttpStatus.BAD_REQUEST);
    }
}
