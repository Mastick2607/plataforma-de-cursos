package com.microservice.enrollment.service;

import com.microservice.enrollment.model.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {

      Enrollment save(Enrollment enrollment);
      List<Long> findAllUserIdsByCourse(Long idCourse);
      boolean isUserEnrolled(Long userId, Long courseId);
}
