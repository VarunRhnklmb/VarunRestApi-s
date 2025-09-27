package com.satya.restapi.EmployeeExceptions;

public class IllegalDepartmentArgumentException extends RuntimeException {
    public IllegalDepartmentArgumentException(String message) {
        super(message);
    }
}
