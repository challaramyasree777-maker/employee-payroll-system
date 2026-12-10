# Employee Payroll Management System

## 1. Project Overview

The Employee Payroll Management System is a Java-based
application designed to manage employee information,
calculate salaries, handle deductions and generate
salary reports.

The system supports three categories of employees:

- Permanent Employee
- Contractual Employee
- Part-time Employee

It provides both a console-based application and a
Swing graphical user interface.

## 2. Technologies Used

- Java 17
- Object-Oriented Programming
- Inheritance and Polymorphism
- Java Swing
- Java Collections Framework
- File Handling
- CSV Export

No external libraries are required.

## 3. Employee Salary Calculations

### Permanent Employee

Gross Salary =
Basic Salary + HRA + DA + Medical Allowance

HRA = 20% of Basic Salary

DA = 10% of Basic Salary

Medical Allowance = 1500

Main Deduction = 12% of Basic Salary

### Contractual Employee

Gross Salary =
Hourly Rate x Hours Worked + 8% Allowance

Main Deduction = 0

### Part-time Employee

Gross Salary =
Hourly Rate x Hours Worked + Shift Allowance

Shift Allowance = 75 x Number of Shifts

Main Deduction = 0

### Net Salary

Net Salary = Gross Salary - Total Deduction

Total Deduction = Main Deduction + Other Deduction

## 4. Project Structure

```text
employee-payroll-system/
|
|-- src/
|   |-- Employee.java
|   |-- PermanentEmployee.java
|   |-- ContractualEmployee.java
|   |-- PartTimeEmployee.java
|   |-- PayrollManager.java
|   |-- PayrollConsole.java
|   |-- Main.java
|   |-- PayrollDashboard.java
|   |-- EmployeeFormDialog.java
|   |-- SalarySlipDialog.java
|   |-- PayrollCsvExporter.java
|   |-- PayrollApp.java
|
|-- test/
|   |-- PayrollTest.java
|
|-- README.md
```

## 5. Requirements

- Java Development Kit (JDK) 17 or later.
- Any Java-compatible IDE or terminal.

## 6. Compile the Project

```bash
mkdir -p out
javac -d out src/*.java
```

## 7. Run the Console Application

```bash
java -cp out Main
```

## 8. Run the GUI Application

```bash
java -cp out PayrollApp
```

The graphical interface requires a computer with
a supported desktop environment.

## 9. Run the Tests

```bash
javac -d out src/*.java test/PayrollTest.java
java -cp out PayrollTest
```

## 10. CSV Export

The dashboard provides an Export CSV option.

The exported report contains:

- Employee ID
- Employee Name
- Employee Category
- Gross Salary
- Main Deduction
- Other Deduction
- Total Deduction
- Net Salary

## 11. Application Features

- Add employees.
- View employee records.
- Calculate gross and net salaries.
- Calculate employee deductions.
- Generate salary slips.
- Remove employee records.
- Calculate total net payroll.
- Export payroll information to CSV.
- View payroll information through a graphical dashboard.

## 12. Data Storage

Employee records are maintained in memory during
the application session. The CSV export feature
allows payroll information to be saved as a file.
