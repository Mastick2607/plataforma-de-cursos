package com.microservice.course.exception;

public class CourseAlreadyExistsException extends RuntimeException {
   public CourseAlreadyExistsException(String message) {
        super(message);
    }

}
