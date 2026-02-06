package com.microservice.student.utils;

import lombok.Getter;

@Getter
public enum ErrorCatalog {

  STUDENT_NOT_FOUND( "ERR_STUDENT_001", "student not found"),
 INVALID_STUDENT("ERR_STUDENT_002", "Invalid product parameters"),
    STUDENT_ALREADY_EXISTS("ERR_STUDENT_003", "A student with this data already exists"),
    COURSE_NOT_FOUND( "ERR_COURSE_001", "Course not found"),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred");

   private final String code;
   private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
