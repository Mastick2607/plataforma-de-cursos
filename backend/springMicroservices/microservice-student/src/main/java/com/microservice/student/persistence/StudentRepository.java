package com.microservice.student.persistence;

import com.microservice.student.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

  /*  @Query("SELECT s FROM Student s WHERE s.courseId = :idCourse")
     List<Student> findAllStudent(Long idCourse);*/

   // List<Student> findAllByCourseId(Long idCourse);

    Optional<Student> findByEmail(String email);


  ///  Optional<Student> findByUsername(String username);

  List<Student> findAllByUserIdIn(List<Long> userIds);

}
