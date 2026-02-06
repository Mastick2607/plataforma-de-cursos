package com.microservice.teacher.mapper;

import com.microservice.teacher.http.response.CoursesWithTeacherResponse;
import com.microservice.teacher.http.response.TeacherWithUserResponse;
import com.microservice.teacher.model.dto.TeacherResponse;
import com.microservice.teacher.model.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface TeacherMapper {

    TeacherResponse toTeacherResponse(Teacher teacher);

    CoursesWithTeacherResponse toCoursesWithTeacherResponse(Teacher teacher);

    TeacherWithUserResponse toTeacherWithUserResponse(Teacher teacher);

}
