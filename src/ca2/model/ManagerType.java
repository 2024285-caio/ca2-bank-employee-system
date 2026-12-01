package ca2.model;

/**
 * MODEL - Valid Manager Types within Emerald Trust Bank.
 * Rank 1 represents the highest leadership tier.
 */
public enum ManagerType {
    HEAD_MANAGER("Head Manager", 1),
    SENIOR_MANAGER("Senior Manager", 2),
    MANAGER("Manager", 3),
    ASSISTANT_MANAGER("Assistant Manager", 4),
    TEAM_LEAD("Team Lead", 5),
    NON_MANAGER("Non-Manager", 6);

    private final String label;
    private final int rank;

    ManagerType(String label, int rank) {
        this.label = label;
        this.rank = rank;
    }

    public String getLabel() {
        return label;
    }

    public int getRank() {
        return rank;
    }

    /** Maps a job title from Applicants_Form.txt to its corresponding ManagerType. */
    public static ManagerType fromJobTitle(String jobTitle) {
        if (jobTitle == null || jobTitle.trim().isEmpty()) {
            return NON_MANAGER;
        }
        String text = jobTitle.trim();
        for (ManagerType type : values()) {
            if (type != NON_MANAGER && type.label.equalsIgnoreCase(text)) {
                return type;
            }
        }
        return NON_MANAGER;
    }

    /**
     * Validates and converts user input (1-based number or exact label).
     * Returns null if the Manager Type does not exist.
     */
    public static ManagerType fromInput(String input) {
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
        for (ManagerType type : values()) {
            if (type.label.equalsIgnoreCase(text)) {
                return type;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return label;
    }
}