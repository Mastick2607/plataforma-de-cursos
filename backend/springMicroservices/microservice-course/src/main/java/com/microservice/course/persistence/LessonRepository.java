package com.microservice.course.persistence;

import com.microservice.course.model.entity.Course;
import com.microservice.course.model.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    @Query("SELECT SUM(l.sizeBytes) FROM Lesson l")
    Long sumAllSizeBytes();
}

