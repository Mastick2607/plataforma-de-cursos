package com.microservice.course.exception;

public class VideoDurationExceededException extends RuntimeException {
  public VideoDurationExceededException(String message) {
    super(message);
  }
}
