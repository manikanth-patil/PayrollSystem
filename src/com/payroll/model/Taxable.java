package com.payroll.model;

/**
 * Anything that has a monthly tax deduction.
 * A class can implement several interfaces, which Java's single class inheritance does not allow.
 */
public interface Taxable {

    /** @return tax deducted per month */
    double calculateTax();
}
