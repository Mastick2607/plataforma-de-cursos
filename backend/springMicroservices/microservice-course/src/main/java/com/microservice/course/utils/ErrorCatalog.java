package com.microservice.course.utils;

import lombok.Getter;

@Getter
public enum ErrorCatalog {

    COURSE_NOT_FOUND( "ERR_COURSE_001", "Course not found"),
    STUDENT_NOT_FOUND( "ERR_STUDENT_001", "student not found"),
    INVALID_COURSE("ERR_COURSE_002", "Invalid course parameters"),
    COURSE_ALREADY_EXISTS("ERR_COURSE_003", "A course with this name already exists"),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred"),
    STORAGE_LIMIT_EXCEEDED("ERR_VIDEO_001", "Storage limit reached"),
    VIDEO_DURATION_EXCEEDED("ERR_VIDEO_002", "Video duration exceeds limit");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }
}