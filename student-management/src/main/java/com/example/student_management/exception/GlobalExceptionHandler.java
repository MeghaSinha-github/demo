package com.example.student_management.exception;

import com.example.student_management.common.ResponseModel;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseModel handleNotFound(ResourceNotFoundException ex) {
        return ResponseModel.notFound(ex.getMessage());
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseModel handleDuplicate(DuplicateResourceException ex) {
        return ResponseModel.alreadyExists(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseModel handleException(Exception ex) {
        return ResponseModel.error(ex.getMessage());
    }

}