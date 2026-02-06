package com.microservice.course.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LessonResponseDto {

    private String title;
    private String description;
    private Integer position;
    private Integer durationSeconds;
    private String type;
    private String contentUrl;
    private boolean freePreview;
}
