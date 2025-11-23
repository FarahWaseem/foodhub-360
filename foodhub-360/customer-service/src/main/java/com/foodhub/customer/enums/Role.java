package com.foodhub.customer.enums;

/**
 * User roles for Role-Based Access Control (RBAC)
 */
public enum Role {
    CUSTOMER("ROLE_CUSTOMER"),
    ADMIN("ROLE_ADMIN"),
    RESTAURANT_OWNER("ROLE_RESTAURANT_OWNER"),
    DELIVERY_DRIVER("ROLE_DELIVERY_DRIVER");

    private final String authority;

    Role(String authority) {
        this.authority = authority;
    }

    public String getAuthority() {
        return authority;
    }
}

