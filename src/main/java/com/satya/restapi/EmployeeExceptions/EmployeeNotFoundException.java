package com.satya.restapi.EmployeeExceptions;

public class EmployeeNotFoundException extends RuntimeException{
	public EmployeeNotFoundException(String Message) {
		super(Message);
		
	}

}
