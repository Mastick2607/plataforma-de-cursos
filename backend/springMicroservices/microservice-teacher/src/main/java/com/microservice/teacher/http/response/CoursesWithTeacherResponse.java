package com.microservice.teacher.http.response;


import com.microservice.teacher.controller.dto.CourseDTO;
import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CoursesWithTeacherResponse {

    private Long id;
    private String name;
    private String lastName;
    private String email;
    private List<CourseDTO> courseDTOList;
}
