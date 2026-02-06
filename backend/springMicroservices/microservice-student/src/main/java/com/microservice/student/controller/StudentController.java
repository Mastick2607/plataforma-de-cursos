package com.microservice.student.controller;

import com.microservice.student.http.response.StudentWithUserResponse;
import com.microservice.student.model.dto.CreateStudentRequest;
import com.microservice.student.model.dto.StudentResponse;
import com.microservice.student.model.entity.Student;
import com.microservice.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveStudent(@Valid @RequestBody CreateStudentRequest request){

        studentService.save(request);
    }

    @GetMapping("/all")
    public List<StudentResponse> findAllStudent(){

         return studentService.findAll();
    }

    @GetMapping("/search/{id}")
    public StudentResponse findById(@PathVariable Long id){

        return studentService.findById(id);
    }

    @GetMapping("/search-complete/{id}")
    public StudentWithUserResponse findStudentWithUserId(@PathVariable Long id){

        return studentService.findStudentWithUserId(id);
    }

    @PostMapping("/search-students-by-user-ids")
    public ResponseEntity<List<StudentResponse>> findAllByUserIds(@RequestBody List<Long> userIds) {
        // Llamada al servicio que ya definimos en el Canvas
        List<StudentResponse> students = studentService.findAllByUserIds(userIds);

        // Retornamos 200 OK incluso si la lista está vacía (según lógica de negocio)
        return ResponseEntity.ok(students);
    }


   //
//    @GetMapping("/search-my-course/{idCourse}")
//    public List<StudentResponse> findByIdCourse(@PathVariable Long idCourse){
//         return studentService.findByIdCourse(idCourse);
//    }

}
