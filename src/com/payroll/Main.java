package com.payroll;

import com.payroll.model.ContractEmployee;
import com.payroll.model.Employee;
import com.payroll.model.FullTimeEmployee;
import com.payroll.model.Manager;
import com.payroll.model.PartTimeEmployee;
import com.payroll.service.PayrollService;
import com.payroll.util.PayslipGenerator;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Console menu for the Employee Payroll System. */
public class Main {

    private static final PayrollService service = new PayrollService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedSampleData();
        System.out.println("=== Employee Payroll System ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> listEmployees(service.getAllEmployees());
                    case 3 -> showPayslip();
                    case 4 -> removeEmployee();
                    case 5 -> listEmployees(service.sortedBySalaryDescending());
                    case 6 -> listEmployees(service.sortedByName());
                    case 7 -> searchByDepartment();
                    case 8 -> showSummary();
                    case 9 -> assignToManager();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (RuntimeException ex) {
                // Custom exceptions carry user-friendly messages
                System.out.println("Error: " + ex.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("""

                ---------------- MENU ----------------
                1. Add employee
                2. View all employees
                3. Generate payslip
                4. Remove employee
                5. Sort by salary (high to low)
                6. Sort by name
                7. Search by department
                8. Payroll summary
                9. Assign employee to a manager
                0. Exit
              
                --------------------------------------""");
    }

    private static void addEmployee() {
        System.out.println("Type: 1) Full-Time  2) Part-Time  3) Contract  4) Manager");
        int type = readInt("Select type: ");
        int id = readInt("ID: ");
        String name = readLine("Name: ");
        String dept = readLine("Department: ");

        Employee employee;
        switch (type) {
            case 1 -> employee = new FullTimeEmployee(id, name, dept,
                    readDouble("Basic salary: "), readDouble("Bonus: "));
            case 2 -> employee = new PartTimeEmployee(id, name, dept,
                    readDouble("Hourly rate: "), readDouble("Hours worked: "));
            case 3 -> employee = new ContractEmployee(id, name, dept,
                    readDouble("Monthly fee: "), readInt("Contract months: "));
            case 4 -> employee = new Manager(id, name, dept,
                    readDouble("Basic salary: "), readDouble("Bonus: "));
            default -> {
                System.out.println("Invalid type.");
                return;
            }
        }
        service.addEmployee(employee);
        System.out.println("Employee added successfully.");
    }

    private static void listEmployees(List<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("No employees to show.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static void showPayslip() {
        int id = readInt("Employee ID: ");
        System.out.println(PayslipGenerator.generate(service.findById(id)));
    }

    private static void removeEmployee() {
        service.removeEmployee(readInt("Employee ID to remove: "));
        System.out.println("Employee removed.");
    }

    private static void searchByDepartment() {
        listEmployees(service.findByDepartment(readLine("Department: ")));
    }

    private static void assignToManager() {
        Employee boss = service.findById(readInt("Manager ID: "));
        if (!(boss instanceof Manager manager)) {
            System.out.println("That employee is not a Manager.");
            return;
        }
        manager.addTeamMember(service.findById(readInt("Employee ID to assign: ")));
        System.out.println("Assigned. Manager now has " + manager.getTeam().size() + " report(s).");
    }

    private static void showSummary() {
        System.out.printf("Employees      : %d%n", service.count());
        System.out.printf("Total Gross    : %,.2f%n", service.totalGrossPayroll());
        System.out.printf("Total Tax      : %,.2f%n", service.totalTax());
        System.out.printf("Total Net      : %,.2f%n", service.totalNetPayroll());
        System.out.println("Gross by department:");
        for (Map.Entry<String, Double> entry : service.payrollByDepartment().entrySet()) {
            System.out.printf("  %-14s %,.2f%n", entry.getKey(), entry.getValue());
        }
    }
    private static void updateEmployee() {
        Employee employee = service.findById(readInt("Employee ID: "));
        String name = readLine("New name (press Enter to keep \"" + employee.getName() + "\"): ");
        if (!name.isBlank()) {
            employee.setName(name);
        }
        String dept = readLine("New department (press Enter to keep \"" + employee.getDepartment() + "\"): ");
        if (!dept.isBlank()) {
            employee.setDepartment(dept);
        }
        System.out.println("Updated: " + employee);
    }
    private static void seedSampleData() {
        Manager manager = new Manager(1, "Anita Rao", "Engineering", 90_000, 20_000);
        FullTimeEmployee dev = new FullTimeEmployee(2, "Ravi Kumar", "Engineering", 60_000, 5_000);
        PartTimeEmployee intern = new PartTimeEmployee(3, "Sneha Patil", "Design", 300, 120);
        ContractEmployee consultant = new ContractEmployee(4, "Arjun Mehta", "Finance", 75_000, 6);

        manager.addTeamMember(dev);
        manager.addTeamMember(intern);

        service.addEmployee(manager);
        service.addEmployee(dev);
        service.addEmployee(intern);
        service.addEmployee(consultant);
    }

    // ---------- safe input helpers ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
