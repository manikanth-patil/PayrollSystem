package com.payroll.model;

/**
 * Hourly employee: paid per hour worked, overtime at 1.5x after 160 hours a month.
 * Overrides calculateTax(): no tax below the monthly threshold, flat 5% above it.
 */
public class PartTimeEmployee extends Employee {

    private static final double REGULAR_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;
    private static final double TAX_THRESHOLD = 25_000;
    private static final double FLAT_TAX_RATE = 0.05;

    private final double hourlyRate;
    private final double hoursWorked;

    public PartTimeEmployee(int id, String name, String department, double hourlyRate, double hoursWorked) {
        super(id, name, department);
        this.hourlyRate = requireNonNegative(hourlyRate, "Hourly rate");
        this.hoursWorked = requireNonNegative(hoursWorked, "Hours worked");
    }

    @Override
    public double calculateSalary() {
        double regular = Math.min(hoursWorked, REGULAR_HOURS);
        double overtime = Math.max(0, hoursWorked - REGULAR_HOURS);
        return (regular * hourlyRate) + (overtime * hourlyRate * OVERTIME_MULTIPLIER);
    }

    @Override
    public double calculateTax() {
        double gross = calculateSalary();
        return gross > TAX_THRESHOLD ? gross * FLAT_TAX_RATE : 0;
    }

    @Override
    public String getType() {
        return "Part-Time";
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}
