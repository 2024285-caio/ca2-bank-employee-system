package ca2.model;

/**
 * MODEL - Valid Departments in Emerald Trust Bank.
 * Used to validate both loaded CSV records and new user input.
 */
public enum Department {
    FINANCE("Finance"),
    ACCOUNTING("Accounting"),
    OPERATIONS("Operations"),
    CUSTOMER_SERVICE("Customer Service"),
    HR("HR"),
    IT_DIGITAL_BANKING("IT & Digital Banking"),
    RETAIL_SALES("Retail & Sales"),
    MARKETING("Marketing");

    private final String label;

    Department(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Validates user input (1-based menu number or exact department name).
     * Returns null if the department does not exist.
     */
    public static Department fromInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }
        String text = input.trim();
        try {
            int number = Integer.parseInt(text);
            if (number >= 1 && number <= values().length) {
                return values()[number - 1];
            }
            return null;
        } catch (NumberFormatException ignored) {
            // Fall through to label check
        }
        for (Department dept : values()) {
            if (dept.label.equalsIgnoreCase(text)) {
                return dept;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return label;
    }
}