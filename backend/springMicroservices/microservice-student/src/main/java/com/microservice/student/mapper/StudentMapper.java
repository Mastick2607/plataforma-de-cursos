package com.microservice.student.mapper;

import com.microservice.student.http.response.StudentWithUserResponse;
import com.microservice.student.model.dto.StudentResponse;
import com.microservice.student.model.entity.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface StudentMapper {

StudentResponse toStudentResponse(Student student);

    StudentWithUserResponse toStudentWithUserResponse(Student student);



}
