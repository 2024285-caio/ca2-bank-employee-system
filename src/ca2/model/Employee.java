package ca2.model;

import java.util.Objects;

/**
 * MODEL - Represents a single employee or applicant at Emerald Trust Bank.
 * Stores Name, Manager Type, and Department as required by the CA2 brief.
 */
public class Employee {
    private final String firstName;
    private final String lastName;
    private final ManagerType managerType;
    private final Department department;

    public Employee(String firstName, String lastName, ManagerType managerType, Department department) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty.");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty.");
        }
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.managerType = Objects.requireNonNull(managerType, "ManagerType cannot be null.");
        this.department = Objects.requireNonNull(department, "Department cannot be null.");
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    /** Full name used as the sorting and binary search key. */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public ManagerType getManagerType() {
        return managerType;
    }

    public Department getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return String.format("%-22s | %-18s | %s",
                getFullName(),
                managerType.getLabel(),
                department.getLabel());
    }
}