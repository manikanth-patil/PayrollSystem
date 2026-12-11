package com.payroll.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manager is a FullTimeEmployee with a management allowance and a team.
 * Demonstrates MULTILEVEL INHERITANCE (Employee -> FullTimeEmployee -> Manager),
 * super calls, and COMPOSITION (a manager HAS a list of team members).
 */
public class Manager extends FullTimeEmployee {

    private static final double ALLOWANCE_PER_REPORT = 2_000;

    private final List<Employee> team = new ArrayList<>();

    public Manager(int id, String name, String department, double basicSalary, double bonus) {
        super(id, name, department, basicSalary, bonus);
    }

    public void addTeamMember(Employee employee) {
        if (employee != null && !team.contains(employee) && !employee.equals(this)) {
            team.add(employee);
        }
    }

    public List<Employee> getTeam() {
        return Collections.unmodifiableList(team);
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (team.size() * ALLOWANCE_PER_REPORT);
    }

    @Override
    public String getType() {
        return "Manager";
    }
}
