package com.microservice.student.service;

import com.microservice.student.http.response.StudentWithUserResponse;
import com.microservice.student.model.dto.CreateStudentRequest;
import com.microservice.student.model.dto.StudentResponse;
import com.microservice.student.model.entity.Student;

import java.util.List;

public interface StudentService {

    List<StudentResponse> findAll();
   StudentResponse findById(Long id);
    StudentWithUserResponse findStudentWithUserId(Long id);
    // 1. MÉTODO EXISTENTE (Para API REST)
   StudentResponse save(CreateStudentRequest request);
    // 2. MÉTODO NUEVO (Para Kafka - Causa del error)
    Student save(Student student); // ¡Añadir esta firma!
    //List<StudentResponse> findByIdCourse(Long idCourse);
    List<StudentResponse> findAllByUserIds(List<Long> userIds);
}
