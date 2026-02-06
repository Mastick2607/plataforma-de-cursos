package com.microservice.course.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SectionDto {
    @NotBlank(message = "Section title is required")
    private String title;

    @NotNull(message = "Section position is required")
    @Positive(message = "Position must be greater than zero")
    private Integer position;

    @Valid
    @NotEmpty(message = "A section must have at least one lesson")
    private List<LessonDto> lessons;
}
