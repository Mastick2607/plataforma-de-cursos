package com.microservice.teacher.controller.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder

public class CourseDTO {

    private Long id;
    private String name;
    private Long idTeacher;
    private String description;
}
