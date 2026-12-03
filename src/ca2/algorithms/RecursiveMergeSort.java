package ca2.algorithms;

import ca2.model.Employee;
import ca2.model.Employee;
import java.util.ArrayList;
import java.util.List;

// merge sort using recursion to sort employees A-Z
// i choose merge sort because it is always O(n log n) even in worst case,
// quick sort can be O(n^2) and bubble sort is too slow for big list
public final class RecursiveMergeSort {

    private RecursiveMergeSort() {
    }

    // return a new sorted list so we dont mess up the original list
    public static List<Employee> sortByName(List<Employee> input) {
        // base case: if 0 or 1 person, already sorted
        if (input == null || input.size() <= 1) {
            return input == null ? new ArrayList<>() : new ArrayList<>(input);
        }

        // split the list in two halfs and sort each side
        int mid = input.size() / 2;
        List<Employee> left = sortByName(new ArrayList<>(input.subList(0, mid)));
        List<Employee> right = sortByName(new ArrayList<>(input.subList(mid, input.size())));
        return merge(left, right);
    }

    // join left and right lists back together in alphabetical order
    private static List<Employee> merge(List<Employee> left, List<Employee> right) {
        List<Employee> merged = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            // ignore upper/lower case when comparing names
            int cmp = String.CASE_INSENSITIVE_ORDER.compare(
                    left.get(i).getFullName(),
                    right.get(j).getFullName()
            );
            if (cmp <= 0) { // <= keeps same order if names are equal
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        // copy any leftover elements from left or right
        while (i < left.size()) {
            merged.add(left.get(i++));
        }
        while (j < right.size()) {
            merged.add(right.get(j++));
        }
        return merged;
    }
}