package com.microservice.enrollment.service;

import com.microservice.enrollment.model.entity.Enrollment;
import com.microservice.enrollment.persistence.EnrollmentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class EnrollmentServiceImpl  implements EnrollmentService{


    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Override
    public Enrollment save(Enrollment enrollment) {


        try {
            // Se intenta guardar...
            Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

            return savedEnrollment;

        } catch (DataIntegrityViolationException e) {
            // Si la DB detecta un eventId duplicado, Hibernate la lanza.
            log.warn("IDEMPOTENCIA DETECTADA: El EventId {} ya fue procesado. Ignorando mensaje duplicado.", enrollment.getEventId());
            return null;

        }
        // return enrollmentRepository.save(enrollment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Long> findAllUserIdsByCourse(Long idCourse) {
        // Usamos el método optimizado del repositorio
        return enrollmentRepository.findUserIdsByCourseId(idCourse);
    }

    @Override
    public boolean isUserEnrolled(Long userId, Long courseId) {
        // Retorna true si ya existe la combinación en la base de datos
        return enrollmentRepository.existsByUserIdAndCourseId(userId, courseId);
    }
}
