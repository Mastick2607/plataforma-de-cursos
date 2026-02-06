package com.microservice.auth.utils;


import lombok.Getter;

@Getter
public enum ErrorCatalog {
    USER_NOT_FOUND( "ERR_USER_001", "User not found"),
    INVALID_USER("ERR_USER_002", "Invalid user parameters"),
    USER_ALREADY_EXISTS("ERR_USER_003", "A user with this data already exists"),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }
}









