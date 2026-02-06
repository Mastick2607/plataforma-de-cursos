package com.microservice.course.http.response;

import com.microservice.course.controller.dto.StudentDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class StudentByCourseResponse {

    private String courseName;
    private Long idTeacher;
    private List<StudentDTO> studentDTOList;

}
