package com.microservice.course.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "msvc-enrollment", url = "localhost:8080/api/enrollment")
public interface EnrollmentClient {

    /**
     * Llama al endpoint de Enrollment para obtener los IDs de usuario.
     * La ruta debe coincidir exactamente con la del controlador de Enrollment.
     * * @param idCourse Identificador del curso
     * @return Lista de IDs de usuario (Long)
     */
    @GetMapping("/search-user-by-course/{idCourse}")
    List<Long> findAllUserIdsByCourse(@PathVariable("idCourse") Long idCourse);
}
