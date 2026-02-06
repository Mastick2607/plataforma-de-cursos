package com.microservice.course.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Ej: "Módulo 1: Fundamentos"

    /**
     * Define el orden del módulo dentro del curso.
     * Permite al profe mover secciones enteras de lugar.
     */
    private Integer position;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC") // Las lecciones se listan ordenadas dentro de la sección
    private List<Lesson> lessons = new ArrayList<>();

    /**
     * MÉTODO HELPER para Lecciones
     */
    public void addLesson(Lesson lesson) {
        if (lessons == null) lessons = new ArrayList<>();
        lessons.add(lesson);
        lesson.setSection(this); // Sincroniza el "hijo" con este "padre"
    }
}

