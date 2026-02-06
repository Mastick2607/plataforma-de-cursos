package com.microservice.course.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class SectionResponseDTO {

    private String title;
    private Integer position;
    private List<LessonResponseDto> lessons;

}
