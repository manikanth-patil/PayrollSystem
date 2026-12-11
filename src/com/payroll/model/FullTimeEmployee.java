package com.payroll.model;

/**
 * Salaried employee: basic pay + HRA (house rent allowance) + bonus.
 * Demonstrates INHERITANCE and METHOD OVERRIDING.
 */
public class FullTimeEmployee extends Employee {

    private static final double HRA_PERCENT = 0.20;

    private final double basicSalary;
    private final double bonus;

    public FullTimeEmployee(int id, String name, String department, double basicSalary, double bonus) {
        super(id, name, department);
        this.basicSalary = requireNonNegative(basicSalary, "Basic salary");
        this.bonus = requireNonNegative(bonus, "Bonus");
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * HRA_PERCENT) + bonus;
    }

    @Override
    public String getType() {
        return "Full-Time";
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getBonus() {
        return bonus;
    }
}
