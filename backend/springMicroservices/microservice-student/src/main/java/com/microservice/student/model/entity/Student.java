package com.microservice.student.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@Table(name = "students", indexes = {
// Definimos un índice para el campo userId
@Index(name = "idx_user_id", columnList = "user_id")
})
@AllArgsConstructor
@NoArgsConstructor

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(name = "last_name")
    private String lastName;

    private String email;

//    @Column(name = "course_id")
//    private Long courseId;


    @Column(name = "user_id",unique = true, nullable = false)
    private Long userId;

}
