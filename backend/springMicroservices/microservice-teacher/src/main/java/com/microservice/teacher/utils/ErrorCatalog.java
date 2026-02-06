package com.microservice.teacher.utils;

import lombok.Getter;

@Getter
public enum ErrorCatalog {

    TEACHER_NOT_FOUND( "ERR_TEACHER_001", "Teacher not found"),
    INVALID_TEACHER("ERR_TEACHER_002", "Invalid teacher parameters"),
    TEACHER_ALREADY_EXISTS("ERR_TEACHER_003", "A teacher with this data already exists"),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
