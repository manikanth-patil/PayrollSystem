package com.payroll.model;

import com.payroll.exception.InvalidEmployeeDataException;

import java.time.LocalDate;

/**
 * Abstract base class for every kind of employee.
 *
 * OOP concepts shown here:
 *  - ABSTRACTION: calculateSalary() and getType() are left to subclasses
 *  - ENCAPSULATION: private fields, validated setters, read-only id
 *  - INTERFACES: implements Payable and Taxable
 *  - TEMPLATE METHOD: getNetSalary() is final and built from the abstract pieces
 */
public abstract class Employee implements Payable, Taxable, Comparable<Employee> {

    private final int id;
    private String name;
    private String department;
    private final LocalDate joinDate;

    protected Employee(int id, String name, String department) {
        if (id <= 0) {
            throw new InvalidEmployeeDataException("ID must be a positive number");
        }
        this.id = id;
        setName(name);
        setDepartment(department);
        this.joinDate = LocalDate.now();
    }

    // ---------- abstract behaviour (each subclass decides) ----------

    @Override
    public abstract double calculateSalary();

    /** Human-readable employee type, e.g. "Full-Time". */
    public abstract String getType();

    // ---------- shared behaviour ----------

    /** Default tax rule, subclasses may override (polymorphism). */
    @Override
    public double calculateTax() {
        return com.payroll.util.TaxCalculator.monthlyTax(calculateSalary());
    }

    /** Template method: same formula for everyone, final so it can't be overridden. */
    public final double getNetSalary() {
        return calculateSalary() - calculateTax();
    }

    // ---------- getters / validated setters ----------

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidEmployeeDataException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new InvalidEmployeeDataException("Department cannot be empty");
        }
        this.department = department.trim();
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    /** Helper for subclasses to validate money values. */
    protected static double requireNonNegative(double value, String field) {
        if (value < 0) {
            throw new InvalidEmployeeDataException(field + " cannot be negative");
        }
        return value;
    }

    // ---------- Object methods ----------

    /** Natural ordering: by ID. Use a Comparator for other orderings. */
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        return id == ((Employee) o).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("%-4d %-18s %-14s %-12s Gross: %10.2f  Net: %10.2f",
                id, name, department, getType(), calculateSalary(), getNetSalary());
    }
}
