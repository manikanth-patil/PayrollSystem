package com.payroll.util;

import com.payroll.model.Employee;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Builds a formatted text payslip for any Employee. */
public final class PayslipGenerator {

    private PayslipGenerator() {
    }

    public static String generate(Employee e) {
        String line = "=".repeat(44);
        String month = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM yyyy"));

        StringBuilder sb = new StringBuilder();
        sb.append(line).append('\n');
        sb.append(String.format("%30s%n", "PAYSLIP - " + month));
        sb.append(line).append('\n');
        sb.append(String.format("Employee ID   : %d%n", e.getId()));
        sb.append(String.format("Name          : %s%n", e.getName()));
        sb.append(String.format("Department    : %s%n", e.getDepartment()));
        sb.append(String.format("Type          : %s%n", e.getType()));
        sb.append(String.format("Joined        : %s%n", e.getJoinDate()));
        sb.append("-".repeat(44)).append('\n');
        sb.append(String.format("Gross Salary  : %,15.2f%n", e.calculateSalary()));
        sb.append(String.format("Tax Deducted  : %,15.2f%n", e.calculateTax()));
        sb.append("-".repeat(44)).append('\n');
        sb.append(String.format("NET SALARY    : %,15.2f%n", e.getNetSalary()));
        sb.append(line).append('\n');
        return sb.toString();
    }
}
