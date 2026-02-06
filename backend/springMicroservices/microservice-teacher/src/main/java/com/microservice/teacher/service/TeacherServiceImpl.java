package com.microservice.teacher.service;

import com.microservice.teacher.client.CourseClient;
import com.microservice.teacher.client.UserClient;
import com.microservice.teacher.controller.dto.CourseDTO;
import com.microservice.teacher.controller.dto.UserDTO;
import com.microservice.teacher.exceptions.TeacherAlreadyExistsException;
import com.microservice.teacher.exceptions.TeacherNotFoundException;
import com.microservice.teacher.http.response.CoursesWithTeacherResponse;
import com.microservice.teacher.http.response.TeacherWithUserResponse;
import com.microservice.teacher.mapper.TeacherMapper;
import com.microservice.teacher.model.dto.CreateTeacherRequest;
import com.microservice.teacher.model.dto.TeacherResponse;
import com.microservice.teacher.model.entity.Teacher;
import com.microservice.teacher.persistence.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl  implements TeacherService{

    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private CourseClient courseClient;

    @Autowired
    private UserClient userClient;


    @Override
    public List<TeacherResponse> findAll() {
        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toTeacherResponse)
                .collect(Collectors.toList());

    }

    @Override
    public TeacherResponse findById(Long id) {
        return teacherRepository.findById(id)
                .map(teacherMapper::toTeacherResponse)
                .orElseThrow(TeacherNotFoundException::new);
    }

    @Override
    public TeacherWithUserResponse findTeacherWithUserId(Long id) {
        return teacherRepository.findById(id)
                .map(teacherMapper::toTeacherWithUserResponse)
                .map(teacherWithUserResponse -> {
                    Long userId =teacherWithUserResponse.getUserId();
                    UserDTO user = userClient.getUserById(userId);

                    teacherWithUserResponse.setUser(user);

                    return teacherWithUserResponse;

                })

                .orElseThrow(TeacherNotFoundException::new);

    }


    @Override
    public TeacherResponse save(CreateTeacherRequest request) {

        teacherRepository.findByEmail(request.getEmail())
                .ifPresent(c -> {
                    // Si Optional contiene un valor (el curso ya existe), lanza la excepción.
                    throw new TeacherAlreadyExistsException("Ya existe un Teacher con el nombre: " + request.getName());
                });

         Teacher teacher = Teacher.builder()
                 .name(request.getName())
                 .lastName(request.getLastName())
                 .email(request.getEmail())
                 .build();

         Teacher savedTeacher = teacherRepository.save(teacher);

         return teacherMapper.toTeacherResponse(savedTeacher);

    }

    @Override
    public Teacher save(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

   public CoursesWithTeacherResponse findTeacherWithCourses(Long id){

        return teacherRepository.findById(id)
                .map(teacherMapper::toCoursesWithTeacherResponse)
                .map(coursesWithTeacherResponse -> {

                    List<CourseDTO> Courses = courseClient.findCoursesByTeacherId(id);

                    coursesWithTeacherResponse.setCourseDTOList(Courses);

                    return coursesWithTeacherResponse;

                })
                .orElseThrow(TeacherNotFoundException::new);
   }
}
