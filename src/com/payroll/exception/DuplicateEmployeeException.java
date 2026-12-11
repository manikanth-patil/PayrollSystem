package com.payroll.exception;

/** Thrown when adding an employee whose ID is already taken. */
public class DuplicateEmployeeException extends RuntimeException {

    public DuplicateEmployeeException(int id) {
        super("Employee already exists with ID: " + id);
    }
}
