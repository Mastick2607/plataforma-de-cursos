package com.microservice.student.consumer;

import com.microservice.shared.event.UserCreatedEvent;
import com.microservice.student.model.entity.Student;
import com.microservice.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import org.springframework.stereotype.Service;

@Service
public class UserEventListener {

@Autowired
    StudentService studentService;

@KafkaListener(topics = "user-events", groupId = "student-profile-group")
    public void handleUserCreatedEvent (UserCreatedEvent event){
          //solo procesa si rol es STUDENT

    if("STUDENT".equals(event.getRole())){
        System.out.println("<- STUDENT: Evento de creación de usuario recibido.");
        System.out.println("<- Creando perfil de estudiante para: " + event.getName() + " " + event.getLastName());

        // 1. Invocar la lógica de negocio para crear el registro en la DB de Student

        Student student = Student.builder()
                .name(event.getName())
                .lastName(event.getLastName())
                .email(event.getEmail())
                //.courseId(event.getCourseId())
                .userId(event.getUserId())
                .build();

        studentService.save(student);
        System.out.println("-> Perfil de estudiante creado exitosamente.");
    }


}


}
