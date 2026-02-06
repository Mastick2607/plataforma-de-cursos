package com.microservice.enrollment.consumer;

import com.microservice.enrollment.model.entity.Enrollment;
import com.microservice.enrollment.model.entity.EnrollmentStatus;
import com.microservice.enrollment.service.EnrollmentServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import com.microservice.shared.event.CourseEnrollmentEventDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class EnrollmentEventListener {

   @Autowired
    private EnrollmentServiceImpl enrollmentService;


    @KafkaListener(topics = "enrollment-events", groupId ="enrollment-group" )
    public void handleEnrollmentCreateEvent( CourseEnrollmentEventDTO event){
        log.info("ENROLLMENT CONSUMER -> Recibido evento de Inscripcion(1)/Pago. EventId: {}", event.getEventId());
        log.info(">>>> Procesando inscripción para el estudiante ID: {}", event.getUserId());

        List<Long> idsToProcess = event.getCourseIds();

        if (idsToProcess == null || idsToProcess.isEmpty()) {
            log.warn("La lista de IDs de cursos está vacía. No se realizará ninguna inscripción.");
            return;
        }

        log.info("Cantidad de cursos a inscribir: {}", idsToProcess.size());

        // IMPORTANTE: Iteramos explícitamente sobre cada ID de la lista
        idsToProcess.forEach(courseId -> {
         try {
         Enrollment enrollment = Enrollment.builder()
                .eventId(event.getEventId())
                .userId(event.getUserId())
                .courseId(courseId)
                .status(EnrollmentStatus.ACTIVE)
                .enrollmentDate(event.getEnrollmentDate())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

                enrollmentService.save(enrollment);
            log.info("Inscripción exitosa: Estudiante {} en Curso {}", event.getUserId(), courseId);
            }
        catch (Exception e){
            log.error("Fallo crítico al procesar la Inscripcion con EventId {}: {}", event.getEventId(), e.getMessage());
            log.error("Error al inscribir al estudiante {} en el curso {}: {}",
                    event.getUserId(), courseId, e.getMessage());
            // Aquí podrías implementar una lógica de reintento o enviar a una Dead Letter Queue (DLQ), por ahora asi
            // Manejo de errores de Kafka...
        }

        });
    }
}

