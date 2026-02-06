package com.microservice.course.controller;


import com.microservice.course.exception.CourseAlreadyExistsException;
import com.microservice.course.exception.CourseNotFoundException;
import com.microservice.course.exception.StorageLimitExceededException;
import com.microservice.course.exception.VideoDurationExceededException;
import com.microservice.course.model.dto.ErrorResponse;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.stream.Collectors;

import static com.microservice.course.utils.ErrorCatalog.*;

@RestControllerAdvice
public class GlobalControllerAdvice {


    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(CourseNotFoundException.class)
    public ErrorResponse handleStudentNotFoundException(){

        return ErrorResponse.builder()
                .code(COURSE_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(COURSE_NOT_FOUND.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception
    ){
        BindingResult result = exception.getBindingResult();

        return ErrorResponse.builder()
                .code(INVALID_COURSE.getCode())
                .status(HttpStatus.BAD_REQUEST)
                .message(INVALID_COURSE.getMessage())
                .detailMessages(result.getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                 .collect(Collectors.toList()))
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(StorageLimitExceededException.class)
    public ErrorResponse handleStorageLimitExceededException(StorageLimitExceededException exception ) {
        return ErrorResponse.builder()
                .code(STORAGE_LIMIT_EXCEEDED.getCode())
                .status(HttpStatus.BAD_REQUEST)
                .message(STORAGE_LIMIT_EXCEEDED.getMessage())
                .detailMessages(Collections.singletonList(exception.getMessage()))
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(VideoDurationExceededException.class)
    public ErrorResponse handleVideoDurationExceededException(VideoDurationExceededException exception ) {
        return ErrorResponse.builder()
                .code(VIDEO_DURATION_EXCEEDED.getCode())
                .status(HttpStatus.BAD_REQUEST)
                .message(VIDEO_DURATION_EXCEEDED.getMessage())
                .detailMessages(Collections.singletonList(exception.getMessage()))
                .timeStamp(LocalDateTime.now())
                .build();
    }


    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(CourseAlreadyExistsException.class)
    public ErrorResponse handleCourseAlreadyExistsException(
            CourseAlreadyExistsException exception
    ){
        return ErrorResponse.builder()

                .code(COURSE_ALREADY_EXISTS.getCode())
                .status(HttpStatus.CONFLICT)
                .message(COURSE_ALREADY_EXISTS.getMessage())
                .detailMessages(Collections.singletonList(exception.getMessage()))
                .timeStamp(LocalDateTime.now())
                .build();
    }


    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleInternalServeError(
            Exception exception
    ){

        return ErrorResponse.builder()
                .code(GENERIC_ERROR.getCode())
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(GENERIC_ERROR.getMessage())
                .detailMessages(Collections.singletonList(exception.getMessage()))
                .timeStamp(LocalDateTime.now())
                .build();
    }

}
