package com.microservice.course.http.response;

import com.microservice.course.controller.dto.StudentDTO;
import com.microservice.course.controller.dto.TeacherDTO;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TeacherByCourseResponse {

    private String name;
    private Long idTeacher;
    private String description;
    private BigDecimal price;
    private String currency;
    private String category;
    private String level;
    private Boolean isPublished;
    private Integer totalDurationMinutes;
    private Integer lessonsCount;
    private TeacherDTO teacherDTO;


}

