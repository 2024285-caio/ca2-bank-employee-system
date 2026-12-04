package ca2.view;

import ca2.model.Department;
import ca2.model.Employee;
import ca2.model.ManagerType;
import ca2.model.MenuOption;
import java.util.List;
import java.util.Scanner;

// VIEW (MVC) - handles all terminal printing and reading user input with Scanner
public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    public void showWelcomeBanner() {
        System.out.println("============================================================");
        System.out.println("   EMERALD TRUST BANK - EMPLOYEE & HIERARCHY SYSTEM (CA2)   ");
        System.out.println("============================================================");
    }

    public String promptFilename() {
        System.out.print("Please enter the filename to read (e.g. Applicants_Form.txt): ");
        return scanner.nextLine().trim();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String error) {
        System.out.println("[Error] " + error);
    }

    // print menu by looping through the MenuOption enum
    public MenuOption promptMenuOption() {
        System.out.println("\n--- MAIN MENU ---");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getOptionNumber() + ". " + option.getLabel());
        }
        System.out.print("Select an option (1-" + MenuOption.values().length + " or name): ");

        while (true) {
            String input = scanner.nextLine();
            MenuOption chosen = MenuOption.fromInput(input);
            if (chosen != null) {
                System.out.println(chosen.name() + " selected");
                return chosen;
            }
            System.out.print("Invalid menu option. Please try again: ");
        }
    }

    public void showSortedEmployees(List<Employee> topEmployees, int totalCount) {
        System.out.println("\n--- SORTED EMPLOYEES (FIRST " + topEmployees.size() + " OF " + totalCount + ") ---");
        System.out.printf("%-4s | %-22s | %-18s | %s%n", "#", "Name", "Manager Type", "Department");
        System.out.println("--------------------------------------------------------------------");
        for (int i = 0; i < topEmployees.size(); i++) {
            System.out.printf("%-4d | %s%n", (i + 1), topEmployees.get(i).toString());
        }
    }

    public String promptSearchName() {
        System.out.print("\nEnter employee name to search (full or first name): ");
        return scanner.nextLine().trim();
    }

    public void showSearchResults(String query, List<Employee> matches, int comparisons, int totalCount) {
        if (matches.isEmpty()) {
            System.out.println("No employee found matching \"" + query + "\" (checked with "
                    + comparisons + " recursive binary search comparisons).");
            return;
        }
        System.out.println("\n--- SEARCH RESULTS (" + matches.size() + " found in "
                + comparisons + " comparisons out of " + totalCount + " records) ---");
        for (Employee emp : matches) {
            System.out.println("Name: " + emp.getFullName()
                    + " | Manager Type: " + emp.getManagerType().getLabel()
                    + " | Department: " + emp.getDepartment().getLabel());
        }
    }

    // ask for valid non-empty name (letters and spaces)
    public String promptValidNamePart(String label) {
        while (true) {
            System.out.print("Enter " + label + ": ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && input.matches("[a-zA-Z\\s'-]+")) {
                return input;
            }
            System.out.println("[Invalid] " + label + " must contain letters and cannot be empty.");
        }
    }

    // show valid ManagerType enum options and loop until user picks a valid one
    public ManagerType promptValidManagerType() {
        System.out.println("\nAvailable Manager Types:");
        ManagerType[] types = ManagerType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getLabel());
        }
        while (true) {
            System.out.print("Choose Manager Type (1-" + types.length + " or exact name): ");
            ManagerType chosen = ManagerType.fromInput(scanner.nextLine());
            if (chosen != null) {
                return chosen;
            }
            System.out.println("[Invalid] That Manager Type does not exist. Try again.");
        }
    }

    // show valid Department enum options and loop until user picks a valid one
    public Department promptValidDepartment() {
        System.out.println("\nAvailable Bank Departments:");
        Department[] departments = Department.values();
        for (int i = 0; i < departments.length; i++) {
            System.out.println((i + 1) + ". " + departments[i].getLabel());
        }
        while (true) {
            System.out.print("Choose Department (1-" + departments.length + " or exact name): ");
            Department chosen = Department.fromInput(scanner.nextLine());
            if (chosen != null) {
                return chosen;
            }
            System.out.println("[Invalid] That Department does not exist. Try again.");
        }
    }

    public void showAddedRecords(List<Employee> addedRecords) {
        System.out.println("\n--- ALL NEWLY ADDED RECORDS (" + addedRecords.size() + ") ---");
        for (int i = 0; i < addedRecords.size(); i++) {
            System.out.printf("%-4d | %s%n", (i + 1), addedRecords.get(i).toString());
        }
    }

    // ask how many records to put in binary tree (must be at least 20)
    public int promptTreeRecordCount(int maxAvailable) {
        while (true) {
            System.out.print("\nHow many employee records to insert in the Binary Tree (minimum 20, max "
                    + maxAvailable + ")? ");
            String input = scanner.nextLine().trim();
            try {
                int count = Integer.parseInt(input);
                if (count >= 20 && count <= maxAvailable) {
                    return count;
                }
                System.out.println("[Invalid] Please enter a number between 20 and " + maxAvailable + ".");
            } catch (NumberFormatException ex) {
                System.out.println("[Invalid] Please type a valid whole number.");
            }
        }
    }

    public void showBinaryTreeHierarchy(List<String> levelOrderLines, int height, int nodeCount) {
        System.out.println("\n--- BANK EMPLOYEE HIERARCHY (LEVEL-ORDER TRAVERSAL) ---");
        for (String line : levelOrderLines) {
            System.out.println(line);
        }
        System.out.println("--------------------------------------------------------");
        System.out.println("Total Node Count : " + nodeCount);
        System.out.println("Tree Height      : " + height + " levels");
    }

    public void close() {
        scanner.close();
    }
}