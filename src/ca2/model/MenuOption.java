package ca2.model;

/**
 * MODEL - Menu options defined as an Enum so the terminal UI and controller
 * avoid magic numbers and iterate cleanly over all available actions.
 */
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

    /**
     * Parses user input by menu number (1-5) or enum/command name.
     * Returns null if the input does not match any menu option.
     */
    public static MenuOption fromInput(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return null;
        }

        try {
            int number = Integer.parseInt(trimmed);
            for (MenuOption option : values()) {
                if (option.optionNumber == number) {
                    return option;
                }
            }
            return null;
        } catch (NumberFormatException ignored) {
            // Try matching by enum name or label below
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