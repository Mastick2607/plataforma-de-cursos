package com.microservice.course.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class CreateCourseRequest {

    @NotBlank(message = "the field name cannot be empty or null")
    private String name;

    @NotNull(message = "Teacher ID is required")
    @Positive(message = "Teacher ID must be greater than zero")
    private Long idTeacher;

    @NotBlank(message = "the field description cannot be empty or null")
    private String description;

    @NotNull(message = "Price is required")
    @PositiveOrZero(message = "Price must be zero or a positive value")
    private BigDecimal price;

    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 5, message = "Currency must be 3 to 5 characters long (ej. USD, COP)")
    private String currency;

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Level is required")
    private String level;

    @NotNull(message = "Total duration is required")
    @Positive(message = "Total duration must be greater than zero")
    private Integer totalDurationMinutes;

    @NotNull(message = "Lessons count is required")
    @Min(value = 1, message = "A course must have at least one lesson")
    private Integer lessonsCount;


    @NotNull(message = "the field startDate cannot be null")
    private LocalDate startDate;

    @NotNull(message = "the field endDate cannot be null")
    private LocalDate endDate;

    // --- AGREGADO: LISTA DE SECCIONES ---
    @NotEmpty(message = "The course must have at least one section")
    @Valid // Importante para validar los objetos dentro de la lista
    private List<SectionDto> sections;

}
