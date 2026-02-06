package com.microservice.course.client;

import com.microservice.course.controller.dto.StudentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "msvc-student", url = "localhost:8080/api/student")
public interface StudentClient {

//    @GetMapping("/search-my-course/{idCourse}")
//    List<StudentDTO>findAllStudentByCourse(@PathVariable (value="idCourse") Long idCourse);

    @PostMapping("/search-students-by-user-ids")
    public List<StudentDTO> findAllStudentsByUserIds(@RequestBody List<Long> userIds);
}

