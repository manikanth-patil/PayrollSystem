# Employee Payroll System

A console-based payroll application in core Java, built to practice object-oriented programming.

## Features
- Add, view, search, sort and remove employees
- Four employee types: Full-Time, Part-Time, Contract and Manager
- Payslip generation (gross salary, tax and net salary)
- Payroll summary with department-wise totals
- Input validation with custom exceptions

## OOP Concepts Used
- **Abstraction:** `Employee` abstract class, `Payable` and `Taxable` interfaces
- **Encapsulation:** private fields with validated setters
- **Inheritance:** `Employee` > `FullTimeEmployee` > `Manager`
- **Polymorphism:** overridden `calculateSalary()` and `calculateTax()`
- **Custom Exceptions:** invalid data, employee not found, duplicate employee

## Project Structure
```
src/com/payroll/
├── Main.java
├── model/       Employee, FullTimeEmployee, PartTimeEmployee,
│                ContractEmployee, Manager, Payable, Taxable
├── service/     PayrollService
├── exception/   InvalidEmployeeDataException, EmployeeNotFoundException,
│                DuplicateEmployeeException
└── util/        TaxCalculator, PayslipGenerator
```

## How to Run
Requires JDK 17 or newer.

**In Eclipse:** right-click `Main.java` and choose Run As > Java Application.

**From the command line (Windows):**
```
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.payroll.Main
```

## Author
Manikanth Patil