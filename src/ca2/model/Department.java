package ca2.model;

// enum with all valid departments of Emerald Trust Bank
// used to validate both the txt file and new employee input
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

    // check user input (number 1-8 or department name) and return null if invalid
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
            // not a number, try matching department name below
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