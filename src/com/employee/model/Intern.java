package com.employee.model;

/**
 * Intern extends Employee - INHERITANCE.
 * Interns get a stipend rather than full salary structure.
 */
public class Intern extends Employee {

    private static final long serialVersionUID = 1L;

    private int stipendMonths;

    public Intern(int id, String name, int age, String email, String department,
                   double baseSalary, int stipendMonths) {
        super(id, name, age, email, department, baseSalary);
        this.stipendMonths = stipendMonths;
    }

    public int getStipendMonths() {
        return stipendMonths;
    }

    public void setStipendMonths(int stipendMonths) {
        if (stipendMonths < 0) {
            throw new IllegalArgumentException("Stipend months cannot be negative.");
        }
        this.stipendMonths = stipendMonths;
    }

    // POLYMORPHISM: Intern-specific salary logic (no bonuses/allowances)
    @Override
    public double calculateNetSalary() {
        return getBaseSalary(); // flat stipend, no extra allowance
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
