package com.microservice.enrollment.controller;

import com.microservice.enrollment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollment")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;


    @GetMapping("/search-user-by-course/{idCourse}")
    public ResponseEntity<List<Long>> findAllUserIdsByCourse(@PathVariable Long idCourse) {
        List<Long> userIds = enrollmentService.findAllUserIdsByCourse(idCourse);
        return ResponseEntity.ok(userIds);
    }

    /**
     * Endpoint para validación desde el microservicio Payment (vía Feign).
     */
    @GetMapping("/is-enrolled")
    public ResponseEntity<Boolean> isUserEnrolledInCourse(@RequestParam("userId") Long userId,
            @RequestParam("courseId") Long courseId) {

        boolean isEnrolled = enrollmentService.isUserEnrolled(userId, courseId);
        return ResponseEntity.ok(isEnrolled);
    }


}
