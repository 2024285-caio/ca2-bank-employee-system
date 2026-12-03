package ca2.model;

// enum for all menu options so we dont use random numbers in switch/if
public enum MenuOption {
    SORT(1, "SORT (Alphabetical A-Z, first 20)"),
    SEARCH(2, "SEARCH (Find employee details)"),
    ADD_RECORDS(3, "ADD RECORDS (New bank employee)"),
    CREATE_BINARY_TREE(4, "CREATE BINARY TREE (Bank hierarchy)"),
    EXIT(5, "EXIT");

    private final int optionNumber;
    private final String label;

    MenuOption(int optionNumber, String label) {
        this.optionNumber = optionNumber;
        this.label = label;
    }

    public int getOptionNumber() {
        return optionNumber;
    }

    public String getLabel() {
        return label;
    }

    // convert what user typed (number 1-5 or text) into MenuOption, or null if wrong
    public static MenuOption fromInput(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return null;
        }

        // first try if user typed a number like 1, 2, 3...
        try {
            int number = Integer.parseInt(trimmed);
            for (MenuOption option : values()) {
                if (option.optionNumber == number) {
                    return option;
                }
            }
            return null;
        } catch (NumberFormatException ignored) {
            // not a number, try matching text below
        }

        String normalized = trimmed.replace(' ', '_').toUpperCase();
        for (MenuOption option : values()) {
            if (option.name().equalsIgnoreCase(normalized)
                    || option.label.equalsIgnoreCase(trimmed)) {
                return option;
            }
        }
        return null;
    }
}