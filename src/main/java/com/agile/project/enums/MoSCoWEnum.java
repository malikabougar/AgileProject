package com.agile.project.enums;


public enum MoSCoWEnum {
    MUST_HAVE("Must Have", 1),
    SHOULD_HAVE("Should Have", 2),
    COULD_HAVE("Could Have", 3),
    WONT_HAVE("Won't Have", 4);

    private final String displayName;
    private final int priorityLevel;

    MoSCoWEnum(String displayName, int priorityLevel) {
        this.displayName = displayName;
        this.priorityLevel = priorityLevel;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }
}