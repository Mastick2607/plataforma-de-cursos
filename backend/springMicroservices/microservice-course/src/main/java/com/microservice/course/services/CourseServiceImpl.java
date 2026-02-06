package com.microservice.course.services;

import com.microservice.course.client.EnrollmentClient;
import com.microservice.course.client.StudentClient;
import com.microservice.course.client.TeacherClient;
import com.microservice.course.controller.dto.StudentDTO;
import com.microservice.course.controller.dto.TeacherDTO;
import com.microservice.course.exception.CourseAlreadyExistsException;
import com.microservice.course.exception.CourseNotFoundException;
import com.microservice.course.http.response.TeacherByCourseResponse;
import com.microservice.course.mapper.CourseMapper;
import com.microservice.course.model.dto.CourseResponse;
import com.microservice.course.model.dto.CreateCourseRequest;
import com.microservice.course.model.entity.Course;
import com.microservice.course.http.response.StudentByCourseResponse;
import com.microservice.course.model.entity.Lesson;
import com.microservice.course.model.entity.LessonType;
import com.microservice.course.model.entity.Section;
import com.microservice.course.persistence.ICourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class CourseServiceImpl implements ICourseService {

    @Autowired
    private ICourseRepository courseRepository;
    @Autowired
    private StudentClient studentClient;
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private TeacherClient teacherClient;
    @Autowired
    private EnrollmentClient enrollmentClient;

//    @Override
//    public List<CourseResponse> findAll() {
//        return courseRepository.findAll()
//                .stream()
//                .map(courseMapper::toCourseResponse)
//                .collect(Collectors.toList());
//    }


    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> findAll() {
        // Usamos una consulta personalizada para evitar el problema N+1
        List<Course> courses = courseRepository.findAll();
        return courses.stream()
                .map(courseMapper::toCourseResponse)
                .toList();
    }

    @Override
    public CourseResponse findById(Long id) {
        return courseRepository.findById(id)
                .map(courseMapper::toCourseResponse)
                .orElseThrow(CourseNotFoundException::new);
    }


@Override
    public TeacherByCourseResponse findCourseWithTeacher(Long id) {
        return courseRepository.findById(id)

                .map(courseMapper::toTeacherByCourseResponse)

                .map(TeacherByCourseResponse -> {
                    Long teacherId = TeacherByCourseResponse.getIdTeacher();

                    TeacherDTO teacher = teacherClient.getTeacherById(teacherId);
                    System.out.println(">>> ID del Profesor buscado: " + teacherId);
                    System.out.println(">>> Respuesta de TeacherClient: " + teacher);

                    TeacherByCourseResponse.setTeacherDTO(teacher);

                    return TeacherByCourseResponse;
                })
                .orElseThrow(CourseNotFoundException::new);
    }





    @Override
    public CourseResponse save(CreateCourseRequest request) {

        // 1. Validar unicidad antes de guardar
        courseRepository.findByName(request.getName())
                .ifPresent(c -> {
                    // Si Optional contiene un valor (el curso ya existe), lanza la excepción.
                    throw new CourseAlreadyExistsException("Ya existe un curso con el nombre: " + request.getName());
                });
    Course course = new Course();
     course.setName(request.getName());
     course.setIdTeacher(request.getIdTeacher());
     course.setDescription(request.getDescription());
     course.setStartDate(request.getStartDate());
     course.setEndDate(request.getEndDate());
     course.setPrice(request.getPrice());
     course.setCurrency(request.getCurrency());
     course.setCategory(request.getCategory());
     course.setLevel(request.getLevel());
     course.setTotalDurationMinutes(request.getTotalDurationMinutes());
     course.setLessonsCount(request.getLessonsCount());


        // 3. Procesar SECCIONES y LECCIONES (Jerarquía)
        if (request.getSections() != null) {
            request.getSections().forEach(sectionDto -> {
                // Crear entidad Sección
                Section section = new Section();
                section.setTitle(sectionDto.getTitle());
                section.setPosition(sectionDto.getPosition());

                // Procesar Lecciones dentro de esta sección
                if (sectionDto.getLessons() != null) {
                    sectionDto.getLessons().forEach(lessonDto -> {
                        Lesson lesson = new Lesson();
                        lesson.setTitle(lessonDto.getTitle());
                        lesson.setDescription(lessonDto.getDescription());
                        lesson.setPosition(lessonDto.getPosition());
                        lesson.setDurationSeconds(lessonDto.getDurationSeconds());
                        // SOLUCIÓN AL ERROR DE TIPO:
                        // Convertimos el String del DTO al Enum de la Entidad
                        try {
                            lesson.setType(LessonType.valueOf(lessonDto.getType().toUpperCase()));
                        } catch (IllegalArgumentException e) {
                            // Manejar error si el String no coincide con ningún valor del Enum
                            throw new RuntimeException("Tipo de lección no válido: " + lessonDto.getType());
                        }
                        //lesson.setContentUrl(lessonDto.getContentUrl());
                        lesson.setFreePreview(lessonDto.isFreePreview());

                        // USAR MÉTODO HELPER DE SECTION
                        section.addLesson(lesson);
                    });
                }

                // USAR MÉTODO HELPER DE COURSE
                course.addSection(section);
            });
        }



     Course savedCourse = courseRepository.save(course);

       return courseMapper.toCourseResponse(savedCourse);
    }



    @Override
    public StudentByCourseResponse findStudentsByIdCourse(Long idCourse) {
       //Consultar el curso
        Course course = courseRepository.findById(idCourse).orElse(new Course());

        //Obtener los estudiantes
      //  List<StudentDTO> studentDTOList = studentClient.findAllStudentByCourse(idCourse) ;
        List<Long> userIds = enrollmentClient.findAllUserIdsByCourse(idCourse);

        if (userIds == null || userIds.isEmpty()) {
            return StudentByCourseResponse.builder()
                    .courseName(course.getName())
                    .idTeacher(course.getIdTeacher())
                    .studentDTOList(List.of()) // Devolvemos lista vacía directamente
                    .build();
        }

        List<StudentDTO> studentDTOList = studentClient.findAllStudentsByUserIds(userIds);

        return  StudentByCourseResponse.builder()
                .courseName(course.getName())
                .idTeacher(course.getIdTeacher())
                .studentDTOList(studentDTOList)
                .build();

    }

    @Override
    public List<CourseResponse> findByIdTeacher(long idTeacher) {
        return courseRepository.
                findAllByIdTeacher(idTeacher)
                .stream()
                .map(courseMapper::toCourseResponse)
                .collect(Collectors.toList());
    }
}
