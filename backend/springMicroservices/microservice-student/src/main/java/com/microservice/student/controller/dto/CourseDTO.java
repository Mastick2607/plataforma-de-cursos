package com.microservice.student.controller.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {
    private Long id;
    private String name;
    private String teacher;
    private String description;
    private BigDecimal price;
    private String currency;
    private String category;
    private String level;
    private Integer totalDurationMinutes;
    private Integer lessonsCount;
}
