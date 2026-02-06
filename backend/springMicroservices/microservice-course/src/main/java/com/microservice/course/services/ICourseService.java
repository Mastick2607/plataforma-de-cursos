package com.microservice.course.services;

import com.microservice.course.http.response.TeacherByCourseResponse;
import com.microservice.course.model.dto.CourseResponse;
import com.microservice.course.model.dto.CreateCourseRequest;
import com.microservice.course.model.entity.Course;
import com.microservice.course.http.response.StudentByCourseResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ICourseService {

  List<CourseResponse> findAll();

  CourseResponse findById(Long id);

  TeacherByCourseResponse findCourseWithTeacher(Long id);
  CourseResponse save(CreateCourseRequest request);

  StudentByCourseResponse findStudentsByIdCourse(Long idCourse);

  List<CourseResponse> findByIdTeacher(long idTeacher);


}
