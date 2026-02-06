package com.microservice.payments.controller;



import com.microservice.payments.exception.AlreadyEnrolledException;
import com.microservice.payments.model.dto.ErrorResponse;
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

import static com.microservice.payments.utils.ErrorCatalog.*;

@RestControllerAdvice
public class GlobalControllerAdvice {


//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    @ExceptionHandler(CourseNotFoundException.class)
//    public ErrorResponse handleStudentNotFoundException(){
//
//        return ErrorResponse.builder()
//                .code(COURSE_NOT_FOUND.getCode())
//                .status(HttpStatus.NOT_FOUND)
//                .message(COURSE_NOT_FOUND.getMessage())
//                .timeStamp(LocalDateTime.now())
//                .build();
//    }
//
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ErrorResponse handleMethodArgumentNotValidException(
//            MethodArgumentNotValidException exception
//    ){
//        BindingResult result = exception.getBindingResult();
//
//        return ErrorResponse.builder()
//                .code(INVALID_COURSE.getCode())
//                .status(HttpStatus.BAD_REQUEST)
//                .message(INVALID_COURSE.getMessage())
//                .detailMessages(result.getFieldErrors()
//                .stream()
//                .map(DefaultMessageSourceResolvable::getDefaultMessage)
//                 .collect(Collectors.toList()))
//                .timeStamp(LocalDateTime.now())
//                .build();
//    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(AlreadyEnrolledException.class)
    public ErrorResponse handleAlreadyEnrolledException(
            AlreadyEnrolledException exception
    ){
        return ErrorResponse.builder()

                .code(USER_ALREADY_ENROLLED.getCode())
                .status(HttpStatus.CONFLICT)
                .message(USER_ALREADY_ENROLLED.getMessage())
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
