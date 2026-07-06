package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.model.Employee;

import java.util.List;

/**
 * Service contract - defines WHAT operations are available without exposing HOW
 * they are implemented (ABSTRACTION via interface).
 */
public interface EmployeeService {

    void addEmployee(Employee employee) throws DuplicateEmployeeException;

    void updateEmployee(int id, String name, int age, String email, double baseSalary)
            throws EmployeeNotFoundException;

    void deleteEmployee(int id) throws EmployeeNotFoundException;

    Employee searchEmployee(int id) throws EmployeeNotFoundException;

    List<Employee> getAllEmployees();

    List<Employee> searchByDepartment(String department);

    List<Employee> searchByName(String name);

    void sortByName();

    void sortBySalary();

    double getTotalSalaryExpense();
}
