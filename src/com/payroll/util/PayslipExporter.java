package com.payroll.util;

import com.payroll.model.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


/** Saves an employee's payslip as a text file inside the "payslips" folder. */
public final class PayslipExporter {

    private static final String FOLDER = "payslips";

    private PayslipExporter() {
    }

    /** @return the path of the file that was written */
    public static Path export(Employee employee) throws IOException {
        Path folder = Paths.get(FOLDER);
        Files.createDirectories(folder);

        String fileName = "payslip_" + employee.getId() + "_"
                + employee.getName().replaceAll("[^A-Za-z0-9]", "_") + ".txt";
        Path file = folder.resolve(fileName);

        Files.writeString(file, PayslipGenerator.generate(employee));
        return file;
    }
}