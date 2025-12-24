package com.app.user.global.security;

public enum UserType {
    CUSTOMER("customer"),
    RESTAURANT("restaurant"),
    DELIVERY("delivery"),
    MANAGEMENT("management");
    private final String type;
    UserType(String type) {
        this.type = type;
    }
    public String getType() {
        return type;
    }
    public static UserType fromType(String type) {
        for (UserType userType : values()) {
            if (userType.type.equalsIgnoreCase(type)) {
                return userType;
            }
        }
        throw new IllegalArgumentException("Unknown Type: " + type);
    }
}
