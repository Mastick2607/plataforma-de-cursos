package com.microservice.teacher.consumer;

import com.microservice.shared.event.UserCreatedEvent;
import com.microservice.shared.event.UserCreatedEventTeacher;
import com.microservice.teacher.model.entity.Teacher;
import com.microservice.teacher.service.TeacherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserEventListener {


    @Autowired
    TeacherServiceImpl teacherService;

    @KafkaListener(topics = "user-events", groupId = "teacher-profile-group")
    public void handleUserCreatedEvent (UserCreatedEvent event){
        //solo procesa si rol es STUDENT

        if("TEACHER".equals(event.getRole())){
            System.out.println("<- TEACHER: Evento de creación de usuario recibido.");
            System.out.println("<- Creando perfil de TEACHER para: " + event.getName() + " " + event.getLastName());

            // 1. Invocar la lógica de negocio para crear el registro en la DB de TEACHER

            Teacher teacher = Teacher.builder()
                    .name(event.getName())
                    .lastName(event.getLastName())
                    .email(event.getEmail())
                    .userId(event.getUserId())
                    .build();

            teacherService.save(teacher);
            System.out.println("-> Perfil de Teacher creado exitosamente.");
        }


    }

}
