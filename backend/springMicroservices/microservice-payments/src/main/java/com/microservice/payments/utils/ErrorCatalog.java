package com.microservice.payments.utils;

import lombok.Getter;

@Getter
public enum ErrorCatalog {

    USER_ALREADY_ENROLLED("ERR_PAYMENT_001", "User is already enrolled in this course"),
    PAYMENT_NOT_FOUND("ERR_PAYMENT_002", "Payment transaction not found"),
    INVALID_PAYMENT_REQUEST("ERR_PAYMENT_003", "Invalid payment parameters"),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }
}