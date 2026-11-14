package com.employee.model;

import java.io.Serializable;

/**
 * Abstract base class representing a generic Employee.
 * Demonstrates ABSTRACTION (abstract methods implemented differently by subclasses)
 * and ENCAPSULATION (private fields with controlled access via getters/setters).
 */
public abstract class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    // Encapsulated fields - not accessible directly from outside the class
    private int id;
    private String name;
    private int age;
    private String email;
    private String department;
    private double baseSalary;

    public Employee(int id, String name, int age, String email, String department, double baseSalary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.department = department;
        setBaseSalary(baseSalary); // goes through validation in setter
    }

    // ---------- Getters ----------
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // ---------- Setters (with basic validation to protect data integrity) ----------
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 18 || age > 65) {
            throw new IllegalArgumentException("Age must be between 18 and 65.");
        }
        this.age = age;
    }

    public void setEmail(String email) {
        if( email == null || email.isBlank() ){
            throw new IllegalArgumnetException("Email cannot empty");
        } 
        if ( !email.contains("@") || email.indexOf("@") != email.lastIndexOf("@") ) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.email = email.trim();
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        this.baseSalary = baseSalary;
    }

    /**
     * ABSTRACT METHOD - each concrete employee type (Manager, Developer, Intern, etc.)
     * must define its own salary calculation logic (POLYMORPHISM).
     */
    public abstract double calculateNetSalary();

    /**
     * ABSTRACT METHOD - each subclass describes its own role.
     */
    public abstract String getRole();

    /**
     * Common formatted display, but calls overridden methods -> runtime polymorphism.
     */
    @Override
    public String toString() {
        return String.format(
                "ID: %-5d | Name: %-15s | Age: %-3d | Role: %-12s | Dept: %-12s | Base: %-10.2f | Net Salary: %-10.2f | Email: %s",
                id, name, age, getRole(), department, baseSalary, calculateNetSalary(), email);
    }
}
