package com.satya.restapi.EmployeeExceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.satya.restapi.module.ApiErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .header("error info", "the employee not found")
                .body(apiErrorResponse);
    }

    @ExceptionHandler(IllegalDepartmentArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalDepartment(IllegalDepartmentArgumentException ex) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .header("error info", "the employee with department not found")
                .body(apiErrorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handlingMethodArgs(MethodArgumentNotValidException ex) {
        Map<String, String> errorMessage = new HashMap<>();
        ex.getBindingResult()
                .getAllErrors()
                .forEach(error -> {
                    String message = error.getDefaultMessage();
                    String fieldName = ((FieldError) error).getField();
                    errorMessage.put(fieldName, message);
                });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .header("error info", "Validations are failed")
                .body(errorMessage);
    }
}
