package com.microservice.course.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LessonDto {
    @NotBlank(message = "Lesson title is required")
    private String title;

    @NotBlank(message = "Lesson description is required")
    private String description;

    @NotNull(message = "Lesson position is required")
    @Positive(message = "Lesson position must be greater than zero")
    private Integer position;

    @NotNull(message = "Duration in seconds is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer durationSeconds;

    @NotBlank(message = "Lesson type is required (e.g., VIDEO, QUIZ, DOCUMENT)")
    private String type;

    //@NotBlank(message = "Content URL is required")
    private String contentUrl;

    private boolean freePreview;
}