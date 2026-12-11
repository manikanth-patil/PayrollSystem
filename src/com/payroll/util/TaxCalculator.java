package com.payroll.util;

/**
 * Simple slab-based income tax calculator (illustrative, not real tax advice).
 * Utility class: private constructor, static methods only.
 */
public final class TaxCalculator {

    private TaxCalculator() {
    }

    /** Annual tax using progressive slabs. */
    public static double annualTax(double annualIncome) {
        double[] limits = {300_000, 700_000, 1_000_000, 1_200_000, 1_500_000};
        double[] rates = {0.00, 0.05, 0.10, 0.15, 0.20, 0.30};

        double tax = 0;
        double previousLimit = 0;
        for (int i = 0; i < limits.length; i++) {
            if (annualIncome > limits[i]) {
                tax += (limits[i] - previousLimit) * rates[i];
                previousLimit = limits[i];
            } else {
                tax += (annualIncome - previousLimit) * rates[i];
                return tax;
            }
        }
        return tax + (annualIncome - previousLimit) * rates[rates.length - 1];
    }

    /** Monthly tax derived from the annualised gross salary. */
    public static double monthlyTax(double monthlyGross) {
        return annualTax(monthlyGross * 12) / 12;
    }
}
