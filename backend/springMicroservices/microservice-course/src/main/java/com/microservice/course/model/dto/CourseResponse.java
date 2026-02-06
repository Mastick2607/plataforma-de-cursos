package com.microservice.course.model.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder

public class CourseResponse {

    private Long id;
    private String name;
    private Long idTeacher;
    private String description;
    private BigDecimal price;
    private String currency;
    private String category;
    private String level;
    private Integer totalDurationMinutes;
    private Integer lessonsCount;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<SectionResponseDTO> sections;


}
