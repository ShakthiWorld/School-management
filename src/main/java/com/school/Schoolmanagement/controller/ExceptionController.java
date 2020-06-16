package com.school.Schoolmanagement.controller;

import com.school.Schoolmanagement.exception.StudentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(value = StudentNotFoundException.class)
    public ResponseEntity<?> handleException(StudentNotFoundException s) {
        return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
    }
}
