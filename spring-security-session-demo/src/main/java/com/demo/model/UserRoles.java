package com.demo.model;

import lombok.Getter;

@Getter
public enum UserRoles {
    ADMIN("ROLE_ADMIN"),
    BASIC_USER("ROLE_BASIC_USER"),
    SUPER_USER("ROLE_SUPER_USER");

    private final String name;

    UserRoles(String name) {
        this.name = name;
    }
}
