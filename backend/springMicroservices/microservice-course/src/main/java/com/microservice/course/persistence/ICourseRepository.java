package com.microservice.course.persistence;

import com.microservice.course.model.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICourseRepository extends JpaRepository<Course, Long> {

    List<Course> findAllByIdTeacher(Long idTeacher);
    Optional<Course> findByName(String name);

}
