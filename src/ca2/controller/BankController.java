package ca2.controller;

import ca2.algorithms.RecursiveBinarySearch;
import ca2.model.BankDataLoader;
import ca2.model.BankRepository;
import ca2.model.Department;
import ca2.model.Employee;
import ca2.model.ManagerType;
import ca2.model.MenuOption;
import ca2.tree.EmployeeBinaryTree;
import ca2.view.ConsoleView;
import java.io.IOException;
import java.util.List;

// CONTROLLER (MVC) - connects the ConsoleView (UI) with BankRepository and algorithms/tree
public class BankController {

    private final BankRepository repository;
    private final ConsoleView view;

    public BankController(BankRepository repository, ConsoleView view) {
        this.repository = repository;
        this.view = view;
    }

    // main program flow: load file first, then loop menu using MenuOption enum
    public void start() {
        view.showWelcomeBanner();
        loadInitialFile();

        boolean running = true;
        while (running) {
            MenuOption choice = view.promptMenuOption();
            switch (choice) {
                case SORT:
                    handleSort();
                    break;
                case SEARCH:
                    handleSearch();
                    break;
                case ADD_RECORDS:
                    handleAddRecord();
                    break;
                case CREATE_BINARY_TREE:
                    handleCreateBinaryTree();
                    break;
                case EXIT:
                    view.showMessage("Exiting Emerald Trust Bank system. Goodbye!");
                    running = false;
                    break;
            }
        }
        view.close();
    }

    // keep asking until user enters a valid file with at least 1 employee
    private void loadInitialFile() {
        while (true) {
            String filename = view.promptFilename();
            try {
                List<Employee> loaded = BankDataLoader.loadFromFile(filename);
                if (loaded.isEmpty()) {
                    view.showError("No valid employee records found in file. Try again.");
                    continue;
                }
                repository.loadEmployees(loaded);
                view.showMessage("File read successfully (" + repository.getTotalCount() + " bank records loaded).");
                return;
            } catch (IOException ex) {
                view.showError(ex.getMessage() + " Please check the filename and try again.");
            }
        }
    }

    private void handleSort() {
        List<Employee> top20 = repository.sortAndGetTop(20);
        view.showSortedEmployees(top20, repository.getTotalCount());
    }

    private void handleSearch() {
        String query = view.promptSearchName();
        RecursiveBinarySearch.SearchResult result = repository.searchByName(query);
        view.showSearchResults(query, result.getMatches(), result.getComparisons(), repository.getTotalCount());
    }

    private void handleAddRecord() {
        view.showMessage("\n--- ADD NEW BANK EMPLOYEE ---");
        String firstName = view.promptValidNamePart("First name");
        String lastName = view.promptValidNamePart("Last name");
        ManagerType managerType = view.promptValidManagerType();
        Department department = view.promptValidDepartment();

        Employee newEmployee = new Employee(firstName, lastName, managerType, department);
        repository.addEmployee(newEmployee);

        view.showMessage("Employee added successfully: " + newEmployee.getFullName());
        view.showAddedRecords(repository.getAddedEmployees());
    }

    private void handleCreateBinaryTree() {
        int total = repository.getTotalCount();
        if (total < 20) {
            view.showError("Need at least 20 records to build the hierarchy tree (currently " + total + ").");
            return;
        }

        int count = view.promptTreeRecordCount(total);
        List<Employee> selected = repository.getEmployeesForHierarchy(count);

        EmployeeBinaryTree tree = new EmployeeBinaryTree();
        for (Employee emp : selected) {
            tree.insertLevelOrder(emp);
        }

        view.showBinaryTreeHierarchy(
                tree.getLevelOrderHierarchy(),
                tree.getHeight(),
                tree.getNodeCount()
        );
    }
}