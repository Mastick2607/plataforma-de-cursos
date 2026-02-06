package com.microservice.teacher.service;

import com.microservice.teacher.http.response.CoursesWithTeacherResponse;
import com.microservice.teacher.http.response.TeacherWithUserResponse;
import com.microservice.teacher.model.dto.CreateTeacherRequest;
import com.microservice.teacher.model.dto.TeacherResponse;
import com.microservice.teacher.model.entity.Teacher;

import java.util.List;

public interface TeacherService {

    List<TeacherResponse> findAll();
    TeacherResponse findById(Long id);
    TeacherWithUserResponse findTeacherWithUserId(Long id);
    //metodo normal save
    TeacherResponse save(CreateTeacherRequest request);
    //metodo para guardar version kafka
    Teacher save (Teacher teacher);
    /* falta el metodo que  que dentro de el llama la consulta de course desde su propio microservicio
    y luego se junta con la llamada de la data del teacher para luego  juntarlos  y al macenarlos en un dto
    con su informacion la llamda del metodo que trae los course a nidados al teacher se llama con un feign desde
    course
    */
    CoursesWithTeacherResponse findTeacherWithCourses(Long id);

}
