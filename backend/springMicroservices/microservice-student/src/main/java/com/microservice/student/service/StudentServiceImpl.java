package com.microservice.student.service;

import com.microservice.student.client.CourseClient;
import com.microservice.student.client.UserClient;
import com.microservice.student.controller.dto.CourseDTO;
import com.microservice.student.controller.dto.UserDTO;
import com.microservice.student.exceptions.StudentAlreadyExistsException;
import com.microservice.student.exceptions.StudentNotFoundException;
import com.microservice.student.http.response.StudentWithUserResponse;
import com.microservice.student.mapper.StudentMapper;
import com.microservice.student.model.dto.CreateStudentRequest;
import com.microservice.student.model.dto.StudentResponse;
import com.microservice.student.model.entity.Student;
import com.microservice.student.persistence.StudentRepository;
import com.microservice.student.utils.ErrorCatalog;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private CourseClient  courseClient;

    @Autowired
    private UserClient userClient;

    @Override
    public List<StudentResponse> findAll() {

        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toStudentResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse findById(Long id) {


       return studentRepository.findById(id)
               .map(studentMapper::toStudentResponse)
               .orElseThrow(StudentNotFoundException::new);
    }

    @Override
    public StudentWithUserResponse findStudentWithUserId(Long id) {
        return  studentRepository.findById(id)
                .map(studentMapper::toStudentWithUserResponse)

                .map(studentWithUserResponse ->{
                        Long userId = studentWithUserResponse.getUserId();

                    UserDTO user = userClient.getUserById(userId);

                    studentWithUserResponse.setUser(user);

                    return studentWithUserResponse;
                })
                .orElseThrow(StudentNotFoundException::new);
    }


    @Override
    public StudentResponse save(CreateStudentRequest request) {

        studentRepository.findByEmail(request.getEmail())
                .ifPresent(s -> {
                    throw new StudentAlreadyExistsException("Ya existe un estudiante con el email: " + request.getEmail());
                });

       // CourseDTO course = courseClient.getCourseById(request.getCourseId());

             /*
                if(course == null || course.getId() == null){
                      throw new StudentNotFoundException();
                }
              */



        // Construir el Student manualmente (no se usa el mapper aquí)
                Student student = Student.builder()
                        .name(request.getName())
                        .lastName(request.getLastName())
                        .email(request.getEmail())
                       // .courseId(course.getId())
                        .build();

                Student savedStudent = studentRepository.save(student);

        // Solo aquí se usa el mapper para convertir la entidad a respuesta
       return studentMapper.toStudentResponse(savedStudent);
    }

    // **NUEVA IMPLEMENTACIÓN DE SOBRECARGA PARA KAFKA**
    @Override
    @Transactional
    public Student save(Student student) {
        // Aquí solo guardamos la entidad que ya viene limpia desde el Listener.
        // No hay necesidad de CourseClient ni de mapeo a StudentResponse.
        return studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> findAllByUserIds(List<Long> userIds) {

        // Validamos que la lista no venga nula para evitar excepciones
        if (userIds == null || userIds.isEmpty()) {
            return List.of();
        }
        return studentRepository.findAllByUserIdIn(userIds)
                .stream()
                .map(studentMapper::toStudentResponse)
                .collect(Collectors.toList());
    }

//    @Override
//    public List<StudentResponse> findByIdCourse(Long idCourse) {
//        return studentRepository.findAllByCourseId(idCourse)
//                .stream()
//                .map(studentMapper::toStudentResponse)
//                .collect(Collectors.toList());
//    }
}
