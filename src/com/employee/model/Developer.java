package com.employee.model;

/**
 * Developer extends Employee - INHERITANCE.
 * Salary depends on programming skill level / tech stack allowance.
 */
public class Developer extends Employee {

    private static final long serialVersionUID = 1L;

    private String primarySkill;
    private int experienceYears;

    public Developer(int id, String name, int age, String email, String department,
                      double baseSalary, String primarySkill, int experienceYears) {
        super(id, name, age, email, department, baseSalary);
        this.primarySkill = primarySkill;
        this.experienceYears = experienceYears;
    }

    public String getPrimarySkill() {
        return primarySkill;
    }

    public void setPrimarySkill(String primarySkill) {
        this.primarySkill = primarySkill;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience cannot be negative.");
        }
        this.experienceYears = experienceYears;
    }

    // POLYMORPHISM: Developer-specific salary logic
    @Override
    public double calculateNetSalary() {
        double experienceBonus = experienceYears * 1000.0;
        double skillAllowance = getBaseSalary() * 0.10; // 10% tech allowance
        return getBaseSalary() + experienceBonus + skillAllowance;
    }

    @Override
    public String getRole() {
        return "Developer";
    }
}
