package com.employee.exception;

/**
 * Custom checked exception thrown when trying to add an employee with an ID
 * that already exists in the system.
 */
public class DuplicateEmployeeException extends Exception {

    private static final long serialVersionUID = 1L;

    public DuplicateEmployeeException(String message) {
        super(message);
    }
}
