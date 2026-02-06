package com.microservice.teacher.controller;

import com.microservice.teacher.exceptions.TeacherAlreadyExistsException;
import com.microservice.teacher.exceptions.TeacherNotFoundException;
import com.microservice.teacher.model.dto.ErrorResponse;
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

import static com.microservice.teacher.utils.ErrorCatalog.*;

@RestControllerAdvice
public class GlobalControllerAdvice {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(TeacherNotFoundException.class)
    public ErrorResponse handleStudentNotFoundException(){
        return  ErrorResponse.builder()
                .code(TEACHER_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(TEACHER_NOT_FOUND.getMessage())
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
                .code(INVALID_TEACHER.getCode())
                .status(HttpStatus.BAD_REQUEST)
                .message(INVALID_TEACHER.getMessage())
                .detailMessages(result.getFieldErrors()
                        .stream()
                        .map(DefaultMessageSourceResolvable::getDefaultMessage)
                        .collect(Collectors.toList()))
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(TeacherAlreadyExistsException.class)
    public ErrorResponse handleCourseAlreadyExistsException(
            TeacherAlreadyExistsException exception
    ){
        return ErrorResponse.builder()

                .code(TEACHER_ALREADY_EXISTS.getCode())
                .status(HttpStatus.CONFLICT)
                .message(TEACHER_ALREADY_EXISTS.getMessage())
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
