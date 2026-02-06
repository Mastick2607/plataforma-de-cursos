package com.microservice.course.controller;

import com.microservice.course.exception.LessonNotFoundException;
import com.microservice.course.http.response.StudentByCourseResponse;
import com.microservice.course.http.response.TeacherByCourseResponse;
import com.microservice.course.model.dto.CourseResponse;
import com.microservice.course.model.dto.CreateCourseRequest;
import com.microservice.course.model.entity.Course;
import com.microservice.course.model.entity.Lesson;
import com.microservice.course.persistence.LessonRepository;
import com.microservice.course.services.ICourseService;
import com.microservice.course.services.VideoStorageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/course")
public class CourseController {

  @Autowired
    private ICourseService courseService;

  @Autowired
  private VideoStorageService videoStorageService;

  @Autowired
  private LessonRepository lessonRepository;

  @PostMapping("/create")
  @ResponseStatus(HttpStatus.CREATED)
    public void saveCourse(@Valid @RequestBody CreateCourseRequest request){

      courseService.save(request);
  }

  @PostMapping("/lessons/{lessonId}/video")
  public ResponseEntity<String> uploadLessonVideo(
          @PathVariable Long lessonId,
          @RequestParam("file") MultipartFile file
  ) throws IOException {
    // 1. Buscas la lección en la DB
    Lesson lesson = lessonRepository.findById(lessonId)
            .orElseThrow(() -> new LessonNotFoundException("Lección no encontrada"));

    // 2. Usas el servicio que creamos para validar y subir a R2
    String videoUrl = videoStorageService.uploadVideo(file);

    // 3. Actualizas la lección con la URL y el tamaño
    lesson.setContentUrl(videoUrl);
    lesson.setSizeBytes(file.getSize());
    lessonRepository.save(lesson);

    return ResponseEntity.ok("Video subido con éxito: " + videoUrl);
  }

  @GetMapping("/all")
public List<CourseResponse> findAllCourse(){

    return courseService.findAll();
  }

    @GetMapping("/search/{id}")
    public CourseResponse findById(@PathVariable Long id){

    return courseService.findById(id);
    }

  @GetMapping("/searchCourse-my-teacher/{idTeacher}")
  public List<CourseResponse> findByIdTeacher(@PathVariable Long idTeacher){
    return courseService.findByIdTeacher(idTeacher);
  }


  @GetMapping("/with-teacher/{id}")
  public TeacherByCourseResponse findCourseWithTeacher(@PathVariable Long id){

    return courseService.findCourseWithTeacher(id);
  }



    @GetMapping("/searchstudent/{idCourse}")
  public StudentByCourseResponse findStudentByIdCourse(@PathVariable Long idCourse){
     return courseService.findStudentsByIdCourse(idCourse);

    }



}

