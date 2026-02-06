package com.microservice.student.client;

import com.microservice.student.controller.dto.CourseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msvc-course", url = "localhost:8080/api/course")
public interface CourseClient {

    @GetMapping("/exists/{id}")
    Boolean existsCourse(@PathVariable Long id);

    @GetMapping("/search/{id}")
    CourseDTO getCourseById(@PathVariable Long id);
}
