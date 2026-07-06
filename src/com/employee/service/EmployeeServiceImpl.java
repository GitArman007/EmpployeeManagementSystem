package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.model.Employee;
import com.employee.util.FileHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Concrete implementation of EmployeeService.
 * Stores employees IN MEMORY using an ArrayList (no database, no JDBC).
 * Data is persisted to a local file via FileHandler so records survive between runs.
 */
public class EmployeeServiceImpl implements EmployeeService {

    private final List<Employee> employeeList;
    private final FileHandler fileHandler;

    public EmployeeServiceImpl(String dataFilePath) {
        this.fileHandler = new FileHandler(dataFilePath);
        this.employeeList = fileHandler.loadEmployees();
    }

    private void persist() {
        fileHandler.saveEmployees(employeeList);
    }

    @Override
    public void addEmployee(Employee employee) throws DuplicateEmployeeException {
        boolean exists = employeeList.stream().anyMatch(e -> e.getId() == employee.getId());
        if (exists) {
            throw new DuplicateEmployeeException("Employee with ID " + employee.getId() + " already exists.");
        }
        employeeList.add(employee);
        persist();
    }

    @Override
    public void updateEmployee(int id, String name, int age, String email, double baseSalary)
            throws EmployeeNotFoundException {
        Employee employee = findById(id);
        if (name != null && !name.trim().isEmpty()) {
            employee.setName(name);
        }
        if (age > 0) {
            employee.setAge(age);
        }
        if (email != null && !email.trim().isEmpty()) {
            employee.setEmail(email);
        }
        if (baseSalary >= 0) {
            employee.setBaseSalary(baseSalary);
        }
        persist();
    }

    @Override
    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        Employee employee = findById(id);
        employeeList.remove(employee);
        persist();
    }

    @Override
    public Employee searchEmployee(int id) throws EmployeeNotFoundException {
        return findById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeList);
    }

    @Override
    public List<Employee> searchByDepartment(String department) {
        return employeeList.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> searchByName(String name) {
        return employeeList.stream()
                .filter(e -> e.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public void sortByName() {
        employeeList.sort(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER));
        persist();
    }

    @Override
    public void sortBySalary() {
        employeeList.sort(Comparator.comparingDouble(Employee::calculateNetSalary).reversed());
        persist();
    }

    @Override
    public double getTotalSalaryExpense() {
        return employeeList.stream().mapToDouble(Employee::calculateNetSalary).sum();
    }

    private Employee findById(int id) throws EmployeeNotFoundException {
        return employeeList.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found."));
    }
}
