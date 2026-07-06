package com.employee.model;

/**
 * Manager extends Employee - INHERITANCE.
 * Adds manager-specific attribute (teamSize) and bonus-based salary calculation.
 */
public class Manager extends Employee {

    private static final long serialVersionUID = 1L;
    private static final double BONUS_PER_TEAM_MEMBER = 500.0;

    private int teamSize;

    public Manager(int id, String name, int age, String email, String department, double baseSalary, int teamSize) {
        super(id, name, age, email, department, baseSalary);
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize < 0) {
            throw new IllegalArgumentException("Team size cannot be negative.");
        }
        this.teamSize = teamSize;
    }

    // POLYMORPHISM: overriding abstract method with Manager-specific logic
    @Override
    public double calculateNetSalary() {
        double bonus = teamSize * BONUS_PER_TEAM_MEMBER;
        double allowance = getBaseSalary() * 0.20; // 20% managerial allowance
        return getBaseSalary() + bonus + allowance;
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
