
package com.agile.project.enums;

public enum StatusEnum {
    TO_DO("À faire"),
    IN_PROGRESS("En cours"),
    DONE("Terminé"),
    BLOCKED("Bloqué");

    private final String displayName;

    StatusEnum(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}