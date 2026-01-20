package com.docencia.tasks.domain.model;

public enum UserRole {
    ROLE_GUEST("INVITADO"),
    ROLE_USER("USER"),
    ROLE_ADMIN("ADMIN");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}