package ca2.algorithms;

import ca2.model.Employee;
import java.util.ArrayList;
import java.util.List;

// recursive binary search on a list that is already sorted A-Z
// i picked binary search instead of linear search because it cuts the list in half each step
// so time is O(log n) instead of O(n) (for 46 people it takes around 6 checks instead of 46)
public final class RecursiveBinarySearch {

    private RecursiveBinarySearch() {
    }

    // small class to return both the employees found and how many comparisons we did
    public static final class SearchResult {
        private final List<Employee> matches;
        private final int comparisons;

        SearchResult(List<Employee> matches, int comparisons) {
            this.matches = matches;
            this.comparisons = comparisons;
        }

        public List<Employee> getMatches() {
            return matches;
        }

        public int getComparisons() {
            return comparisons;
        }
    }

    // main search method - works for full name ("John Smith") or first part ("John")
    public static SearchResult search(List<Employee> sortedList, String query) {
        List<Employee> matches = new ArrayList<>();
        if (sortedList == null || sortedList.isEmpty() || query == null || query.trim().isEmpty()) {
            return new SearchResult(matches, 0);
        }

        String key = query.trim();
        int[] comparisons = new int[1]; // array with 1 number so recursion can add to it

        int index = binarySearch(sortedList, 0, sortedList.size() - 1, key, comparisons);
        if (index >= 0) {
            // if more than 1 person starts with the same name, check left and right neighbors
            int left = index;
            while (left > 0 && startsWithName(sortedList.get(left - 1), key)) {
                left--;
            }
            int right = index;
            while (right < sortedList.size() - 1 && startsWithName(sortedList.get(right + 1), key)) {
                right++;
            }
            for (int i = left; i <= right; i++) {
                matches.add(sortedList.get(i));
            }
        }

        return new SearchResult(matches, comparisons[0]);
    }

    // recursive binary search like in class: (list, low, high, key)
    private static int binarySearch(List<Employee> list, int low, int high, String key, int[] comparisons) {
        // base case: not found
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;
        comparisons[0]++;

        String fullName = list.get(mid).getFullName();
        String prefix = fullName.substring(0, Math.min(fullName.length(), key.length()));
        int cmp = String.CASE_INSENSITIVE_ORDER.compare(key, prefix);

        if (cmp == 0) {
            return mid; // found it
        } else if (cmp < 0) {
            return binarySearch(list, low, mid - 1, key, comparisons); // search left side
        } else {
            return binarySearch(list, mid + 1, high, key, comparisons); // search right side
        }
    }

    private static boolean startsWithName(Employee employee, String key) {
        return employee.getFullName().regionMatches(true, 0, key, 0, key.length());
    }
}