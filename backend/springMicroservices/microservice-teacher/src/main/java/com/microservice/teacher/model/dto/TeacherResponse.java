package com.microservice.teacher.model.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TeacherResponse {

    private Long id;
    private String name;
    private String lastName;
    private String email;
    private Long userId;
}
