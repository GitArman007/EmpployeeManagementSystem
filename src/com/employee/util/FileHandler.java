package com.employee.util;

import com.employee.model.Employee;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles saving/loading the employee list to/from a local file on disk.
 * Uses plain Java object serialization - NOT a database, NOT JDBC.
 * This gives the application simple persistence between runs.
 */
public class FileHandler {

    private final String filePath;

    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Saves the given list of employees to the data file.
     */
    @SuppressWarnings("unchecked")
    public void saveEmployees(List<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(new ArrayList<>(employees));
        } catch (IOException e) {
            System.out.println("Error saving data to file: " + e.getMessage());
        }
    }

    /**
     * Loads the employee list from the data file.
     * Returns an empty list if the file doesn't exist yet (first run).
     */
    @SuppressWarnings("unchecked")
    public List<Employee> loadEmployees() {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                return (List<Employee>) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data from file: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
