package com.payroll.model;

/**
 * Contract employee: fixed monthly fee, no bonus, flat 10% TDS (tax deducted at source).
 */
public class ContractEmployee extends Employee {

    private static final double TDS_RATE = 0.10;

    private final double monthlyFee;
    private final int contractMonths;

    public ContractEmployee(int id, String name, String department, double monthlyFee, int contractMonths) {
        super(id, name, department);
        this.monthlyFee = requireNonNegative(monthlyFee, "Monthly fee");
        if (contractMonths <= 0) {
            throw new com.payroll.exception.InvalidEmployeeDataException("Contract months must be positive");
        }
        this.contractMonths = contractMonths;
    }

    @Override
    public double calculateSalary() {
        return monthlyFee;
    }

    @Override
    public double calculateTax() {
        return monthlyFee * TDS_RATE;
    }

    @Override
    public String getType() {
        return "Contract";
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public int getContractMonths() {
        return contractMonths;
    }
}
