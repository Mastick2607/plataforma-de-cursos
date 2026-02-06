package com.microservice.student.model.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder

public class StudentResponse {
    private Long id;
    private String name;
    private String lastName;
    private String email;
    // private Long courseId;
    private Long userId;
}

