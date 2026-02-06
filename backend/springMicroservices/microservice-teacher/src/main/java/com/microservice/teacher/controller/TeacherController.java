package com.microservice.teacher.controller;

import com.microservice.teacher.http.response.CoursesWithTeacherResponse;
import com.microservice.teacher.http.response.TeacherWithUserResponse;
import com.microservice.teacher.model.dto.CreateTeacherRequest;
import com.microservice.teacher.model.dto.TeacherResponse;
import com.microservice.teacher.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
public void saveTeacher(@Valid @RequestBody CreateTeacherRequest request){
       teacherService.save(request);
    }

    @GetMapping("/all")
    public List<TeacherResponse> findAllTeacher(){
        return teacherService.findAll();
    }

    @GetMapping("/search/{id}")
    public TeacherResponse findById(@PathVariable Long id){

          return teacherService.findById(id);
    }

    @GetMapping("/search-complete/{id}")
    public TeacherWithUserResponse findTeacherWithUserId(@PathVariable Long id){

        return teacherService.findTeacherWithUserId(id);
    }


@GetMapping("/with-courses/{idTeacher}")
    public CoursesWithTeacherResponse findTeacherWithCourses(@PathVariable Long idTeacher){
        return teacherService.findTeacherWithCourses(idTeacher);
}





}
