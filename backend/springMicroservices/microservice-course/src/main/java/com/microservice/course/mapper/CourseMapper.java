package com.microservice.course.mapper;


import com.microservice.course.http.response.TeacherByCourseResponse;
import com.microservice.course.model.dto.CourseResponse;
import com.microservice.course.model.dto.LessonResponseDto;
import com.microservice.course.model.dto.SectionResponseDTO;
import com.microservice.course.model.entity.Course;
import com.microservice.course.model.entity.Lesson;
import com.microservice.course.model.entity.Section;
import org.mapstruct.Mapper;

import java.util.Collections;

@Mapper(componentModel = "Spring")
public interface CourseMapper {

    CourseResponse toCourseResponse (Course course);
    TeacherByCourseResponse toTeacherByCourseResponse (Course course);



}
