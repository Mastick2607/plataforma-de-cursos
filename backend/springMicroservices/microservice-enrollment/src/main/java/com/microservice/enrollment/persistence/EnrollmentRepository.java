package com.microservice.enrollment.persistence;

import com.microservice.enrollment.model.entity.Enrollment;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository  extends JpaRepository <Enrollment, Long> {

    /**
     * Busca todos los registros de inscripción para un curso específico.
     * @param courseId ID del curso a consultar
     * @return Lista de inscripciones
       */
    List<Enrollment> findAllByCourseId(Long courseId);

    /**
     * Versión optimizada que devuelve directamente los IDs de usuario.
     * Esto evita cargar toda la entidad Enrollment en memoria si solo queremos los IDs.
     */
    @Query("SELECT e.userId FROM Enrollment e WHERE e.courseId = :courseId")
    List<Long> findUserIdsByCourseId(@Param("courseId") Long courseId);


    /**
     * Verifica si existe un registro de inscripción para un usuario (estudiante) y curso específicos.

     */
    boolean existsByUserIdAndCourseId(Long userId, Long courseId);

}
