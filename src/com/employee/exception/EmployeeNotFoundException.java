package com.employee.exception;

/**
 * Custom checked exception thrown when an employee ID is not found in the system.
 */
public class EmployeeNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
