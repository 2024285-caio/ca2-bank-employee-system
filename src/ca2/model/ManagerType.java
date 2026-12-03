package ca2.model;

// enum with all manager types we can have in the bank
// rank 1 is top boss, rank 6 is normal staff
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

    // match job title from the txt file to one of the enum values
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

    // check what user typed (number 1-6 or name) and return null if invalid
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
            // not a number, try matching the text name below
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