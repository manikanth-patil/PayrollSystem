package com.payroll.exception;

/** Thrown when an employee ID does not exist in the system. */
public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(int id) {
        super("Employee not found with ID: " + id);
    }
}
