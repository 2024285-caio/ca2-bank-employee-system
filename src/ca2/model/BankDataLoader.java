package ca2.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * MODEL - Reads employee records from a CSV text file (e.g. Applicants_Form.txt)
 * and converts each valid row into an Employee object for Emerald Trust Bank.
 */
public final class BankDataLoader {

    private BankDataLoader() {
        // utility class
    }

    /**
     * Loads employees from the given filename.
     * Throws IOException if the file does not exist or cannot be read.
     */
    public static List<Employee> loadFromFile(String filename) throws IOException {
        if (filename == null || filename.trim().isEmpty()) {
            throw new IOException("Filename cannot be empty.");
        }

        File file = new File(filename.trim());
        if (!file.exists() || !file.isFile()) {
            throw new IOException("File not found: " + filename.trim());
        }

        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (isHeader) {
                    isHeader = false;
                    continue; // Skip CSV header row
                }

                Employee employee = parseLine(line);
                if (employee != null) {
                    employees.add(employee);
                }
            }
        }
        return employees;
    }

    private static Employee parseLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 8) {
            return null;
        }

        String firstName = parts[0].trim();
        String lastName = parts[1].trim();
        String departmentText = parts[5].trim();
        String jobTitle = parts[7].trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            return null;
        }

        Department department = Department.fromInput(departmentText);
        if (department == null) {
            return null; // Ignore rows with unknown departments
        }

        ManagerType managerType = ManagerType.fromJobTitle(jobTitle);
        return new Employee(firstName, lastName, managerType, department);
    }
}