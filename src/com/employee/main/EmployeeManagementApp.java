package com.employee.main;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.model.Developer;
import com.employee.model.Employee;
import com.employee.model.Intern;
import com.employee.model.Manager;
import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point of the Employee Management System.
 * A console, menu-driven application built with core Java only.
 * No database, no JDBC - data lives in memory and is persisted to a local file.
 */
public class EmployeeManagementApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService employeeService = new EmployeeServiceImpl("employees.dat");

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM (Core Java)");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployeeFlow();
                case 2 -> viewAllEmployees();
                case 3 -> searchEmployeeFlow();
                case 4 -> updateEmployeeFlow();
                case 5 -> deleteEmployeeFlow();
                case 6 -> searchByDepartmentFlow();
                case 7 -> searchByNameFlow();
                case 8 -> { employeeService.sortByName(); System.out.println("Employees sorted by name.\n"); }
                case 9 -> { employeeService.sortBySalary(); System.out.println("Employees sorted by net salary (desc).\n"); }
                case 10 -> System.out.printf("Total salary expense: %.2f%n%n", employeeService.getTotalSalaryExpense());
                case 0 -> {
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--------------- MENU ---------------");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Search by Department");
        System.out.println("7. Search by Name");
        System.out.println("8. Sort by Name");
        System.out.println("9. Sort by Net Salary");
        System.out.println("10. Total Salary Expense");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addEmployeeFlow() {
        System.out.println("Select Employee Type: 1. Manager  2. Developer  3. Intern");
        int type = readInt("Enter type: ");

        int id = readInt("Enter ID: ");
        String name = readString("Enter Name: ");
        int age = readInt("Enter Age: ");
        String email = readString("Enter Email: ");
        String department = readString("Enter Department: ");
        double baseSalary = readDouble("Enter Base Salary: ");

        try {
            Employee employee;
            switch (type) {
                case 1 -> {
                    int teamSize = readInt("Enter Team Size: ");
                    employee = new Manager(id, name, age, email, department, baseSalary, teamSize);
                }
                case 2 -> {
                    String skill = readString("Enter Primary Skill (e.g. Java, Python): ");
                    int exp = readInt("Enter Years of Experience: ");
                    employee = new Developer(id, name, age, email, department, baseSalary, skill, exp);
                }
                case 3 -> {
                    int months = readInt("Enter Stipend Duration (months): ");
                    employee = new Intern(id, name, age, email, department, baseSalary, months);
                }
                default -> {
                    System.out.println("Invalid employee type.\n");
                    return;
                }
            }
            employeeService.addEmployee(employee);
            System.out.println("Employee added successfully!\n");
        } catch (DuplicateEmployeeException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void viewAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.\n");
            return;
        }
        System.out.println("---------------- ALL EMPLOYEES ----------------");
        employees.forEach(System.out::println);
        System.out.println();
    }

    private static void searchEmployeeFlow() {
        int id = readInt("Enter Employee ID to search: ");
        try {
            Employee employee = employeeService.searchEmployee(id);
            System.out.println(employee + "\n");
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void updateEmployeeFlow() {
        int id = readInt("Enter Employee ID to update: ");
        System.out.println("Leave blank / enter 0 or -1 to skip a field.");
        String name = readString("New Name: ");
        int age = readInt("New Age: ");
        String email = readString("New Email: ");
        double salary = readDouble("New Base Salary: ");

        try {
            employeeService.updateEmployee(id, name, age, email, salary);
            System.out.println("Employee updated successfully!\n");
        } catch (EmployeeNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void deleteEmployeeFlow() {
        int id = readInt("Enter Employee ID to delete: ");
        try {
            employeeService.deleteEmployee(id);
            System.out.println("Employee deleted successfully!\n");
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void searchByDepartmentFlow() {
        String department = readString("Enter Department name: ");
        List<Employee> results = employeeService.searchByDepartment(department);
        if (results.isEmpty()) {
            System.out.println("No employees found in department: " + department + "\n");
        } else {
            results.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void searchByNameFlow() {
        String name = readString("Enter Name (or part of it): ");
        List<Employee> results = employeeService.searchByName(name);
        if (results.isEmpty()) {
            System.out.println("No employees found matching: " + name + "\n");
        } else {
            results.forEach(System.out::println);
            System.out.println();
        }
    }

    // ---------- Input helper methods (basic input validation) ----------
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
