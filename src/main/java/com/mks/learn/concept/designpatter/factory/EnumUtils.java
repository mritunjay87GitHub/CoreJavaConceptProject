package com.mks.learn.concept.designpatter.factory;

public enum EnumUtils {
    ORG("ORG"),
    USER("USER"),
    ROLE("ROLE");

    private String displayName;

    public String getDisplayName() {
        return displayName;
    }

    public String getValue() {
        return this.name();
    }

    private EnumUtils(String displayName) {
        this.displayName = displayName;
    }
}
