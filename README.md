Employee Payroll System (Core Java, OOP)
A console-based payroll application built with plain core Java: no Maven, no Gradle, no frameworks. It is designed to demonstrate object-oriented programming concepts.
Features
Four employee types: Full-Time, Part-Time (hourly + overtime), Contract (flat TDS), Manager (team allowance)
Add, view, search, sort and remove employees
Payslip generation with gross, tax and net salary
Payroll summary with department-wise totals
Slab-based tax calculation
Input validation with custom exceptions
OOP Concepts Used
Concept	Where
Abstraction	`Employee` abstract class; `Payable` and `Taxable` interfaces
Encapsulation	Private fields, validated setters, read-only `id`
Inheritance	`Employee` -> `FullTimeEmployee` -> `Manager` (multilevel)
Polymorphism	`calculateSalary()` and `calculateTax()` overridden; `PayrollService` works on `Employee` references
Interfaces	`Payable`, `Taxable`, `Comparable<Employee>`
Composition	`Manager` has a `List<Employee>` team
Template Method	`Employee.getNetSalary()` is `final` and built from the abstract pieces
Custom exceptions	`InvalidEmployeeDataException`, `EmployeeNotFoundException`, `DuplicateEmployeeException`
Collections and Streams	`LinkedHashMap`, `Comparator`, `groupingBy` in `PayrollService`
Project Structure
```
payroll-java/
└── src/com/payroll/
    ├── Main.java                  # console menu (package com.payroll)
    ├── model/                     # package com.payroll.model
    │   ├── Payable.java
    │   ├── Taxable.java
    │   ├── Employee.java
    │   ├── FullTimeEmployee.java
    │   ├── PartTimeEmployee.java
    │   ├── ContractEmployee.java
    │   └── Manager.java
    ├── service/                   # package com.payroll.service
    │   └── PayrollService.java
    ├── exception/                 # package com.payroll.exception
    │   ├── InvalidEmployeeDataException.java
    │   ├── EmployeeNotFoundException.java
    │   └── DuplicateEmployeeException.java
    └── util/                      # package com.payroll.util
        ├── TaxCalculator.java
        └── PayslipGenerator.java
```
Run (Windows Command Prompt)
Requires JDK 17 or newer.
```bat
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.payroll.Main
```
Run (Linux / macOS / Git Bash)
```bash
javac -d out $(find src -name "*.java")
java -cp out com.payroll.Main
```
Possible Extensions
Save and load employees from a file or MySQL via JDBC
Export payslips to PDF
Add a `Builder` for employee creation or a `Factory` for employee types