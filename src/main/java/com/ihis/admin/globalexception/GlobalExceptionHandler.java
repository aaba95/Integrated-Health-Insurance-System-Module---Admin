package com.ihis.admin.globalexception;



import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error ->
//                errors.put(error.getField(), error.getDefaultMessage()));
//
//        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//    }
	
	  // Handle custom CaseWorkerAlreadyExistException
    @ExceptionHandler(CaseWorkerAlreadyExistException.class)
    public ResponseEntity<Map<String, String>> handleCaseWorkerAlreadyExistException(CaseWorkerAlreadyExistException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());  // message from exception
        return new ResponseEntity<>(error, HttpStatus.CONFLICT); // 409 Conflict is best for "already exists"
    }
	
}