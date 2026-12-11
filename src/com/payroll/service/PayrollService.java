package com.payroll.service;

import com.payroll.exception.DuplicateEmployeeException;
import com.payroll.exception.EmployeeNotFoundException;
import com.payroll.model.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Business logic layer. Works only with the Employee abstraction:
 * it never needs to know which subclass it is dealing with (POLYMORPHISM).
 */
public class PayrollService {

    private final Map<Integer, Employee> employees = new LinkedHashMap<>();

    public void addEmployee(Employee employee) {
        if (employees.containsKey(employee.getId())) {
            throw new DuplicateEmployeeException(employee.getId());
        }
        employees.put(employee.getId(), employee);
    }

    public Employee findById(int id) {
        Employee employee = employees.get(id);
        if (employee == null) {
            throw new EmployeeNotFoundException(id);
        }
        return employee;
    }

    public void removeEmployee(int id) {
        findById(id); // throws if missing
        employees.remove(id);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    public List<Employee> sortedBySalaryDescending() {
        return employees.values().stream()
                .sorted(Comparator.comparingDouble(Employee::calculateSalary).reversed())
                .collect(Collectors.toList());
    }

    public List<Employee> sortedByName() {
        return employees.values().stream()
                .sorted(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Employee> findByDepartment(String department) {
        return employees.values().stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department.trim()))
                .collect(Collectors.toList());
    }

    public double totalGrossPayroll() {
        return employees.values().stream().mapToDouble(Employee::calculateSalary).sum();
    }

    public double totalTax() {
        return employees.values().stream().mapToDouble(Employee::calculateTax).sum();
    }

    public double totalNetPayroll() {
        return employees.values().stream().mapToDouble(Employee::getNetSalary).sum();
    }

    /** Gross payroll grouped by department. */
    public Map<String, Double> payrollByDepartment() {
        return employees.values().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        java.util.TreeMap::new,
                        Collectors.summingDouble(Employee::calculateSalary)));
    }

    public int count() {
        return employees.size();
    }
}
