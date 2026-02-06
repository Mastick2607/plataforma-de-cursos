package com.microservice.teacher.client;

import com.microservice.teacher.controller.dto.CourseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "msvc-course", url = "localhost:8080/api/course")

public interface CourseClient {

    @GetMapping("/searchCourse-my-teacher/{idTeacher}")
    List<CourseDTO> findCoursesByTeacherId(@PathVariable Long idTeacher);



}
