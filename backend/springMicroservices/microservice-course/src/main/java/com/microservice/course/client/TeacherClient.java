package com.microservice.course.client;


import com.microservice.course.controller.dto.TeacherDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "msvc-teacher", url = "localhost:8080/api/teacher")
public interface TeacherClient {

    @GetMapping("/search/{id}")
    TeacherDTO getTeacherById(@PathVariable("id") Long id);


}
