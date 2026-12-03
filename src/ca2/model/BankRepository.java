package ca2.model;

import ca2.algorithms.RecursiveBinarySearch;
import ca2.algorithms.RecursiveMergeSort;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// model class that keeps all bank employees in memory
// also keeps track of new records added by the user
public class BankRepository {

    private final List<Employee> allEmployees = new ArrayList<>();
    private final List<Employee> addedEmployees = new ArrayList<>();
    private List<Employee> sortedEmployees = new ArrayList<>();

    public void loadEmployees(List<Employee> loaded) {
        allEmployees.clear();
        addedEmployees.clear();
        if (loaded != null) {
            allEmployees.addAll(loaded);
        }
        // sort a copy right away so binary search is always ready
        sortedEmployees = RecursiveMergeSort.sortByName(allEmployees);
    }

    public boolean isEmpty() {
        return allEmployees.isEmpty();
    }

    public int getTotalCount() {
        return allEmployees.size();
    }

    // sort all employees A-Z with merge sort and return only the first N (20)
    public List<Employee> sortAndGetTop(int limit) {
        sortedEmployees = RecursiveMergeSort.sortByName(allEmployees);
        int count = Math.min(limit, sortedEmployees.size());
        return new ArrayList<>(sortedEmployees.subList(0, count));
    }

    // search in the sorted list using recursive binary search
    public RecursiveBinarySearch.SearchResult searchByName(String nameQuery) {
        if (sortedEmployees.size() != allEmployees.size()) {
            sortedEmployees = RecursiveMergeSort.sortByName(allEmployees);
        }
        return RecursiveBinarySearch.search(sortedEmployees, nameQuery);
    }

    // add new employee to memory and update the sorted list
    public void addEmployee(Employee employee) {
        allEmployees.add(employee);
        addedEmployees.add(employee);
        sortedEmployees = RecursiveMergeSort.sortByName(allEmployees);
    }

    public List<Employee> getAddedEmployees() {
        return Collections.unmodifiableList(addedEmployees);
    }

    // return at least 20 employees ordered by manager rank so top managers stay at top of tree
    public List<Employee> getEmployeesForHierarchy(int count) {
        List<Employee> ordered = new ArrayList<>(allEmployees);
        ordered.sort(Comparator.comparingInt(emp -> emp.getManagerType().getRank()));
        int limit = Math.min(count, ordered.size());
        return new ArrayList<>(ordered.subList(0, limit));
    }
}