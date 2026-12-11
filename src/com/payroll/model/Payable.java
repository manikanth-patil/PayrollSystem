package com.payroll.model;

/**
 * Anything that earns a gross monthly salary.
 * Demonstrates ABSTRACTION through an interface.
 */
public interface Payable {

    /** @return gross monthly salary before tax */
    double calculateSalary();
}
