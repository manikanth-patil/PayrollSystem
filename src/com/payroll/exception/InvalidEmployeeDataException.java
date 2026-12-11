package com.payroll.exception;

/** Thrown when employee data fails validation (blank name, negative pay, and so on). */
public class InvalidEmployeeDataException extends RuntimeException {

    public InvalidEmployeeDataException(String message) {
        super(message);
    }
}
