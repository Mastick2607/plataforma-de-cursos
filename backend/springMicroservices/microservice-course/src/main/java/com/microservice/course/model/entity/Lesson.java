package com.microservice.course.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Ej: "Instalación de herramientas"
    private String description;

    /**
     * Define el orden de la clase dentro de su sección.
     * Es crucial para que el alumno siga el hilo conductor del curso.
     */
    private Integer position;

    // Duración para calcular el tiempo total del curso
    private Integer durationSeconds;

    @Enumerated(EnumType.STRING)
    private LessonType type; // Define si es VIDEO, QUIZ, etc.

    // Puntero al recurso físico (Cloudflore)
    private String contentUrl;

    private Long sizeBytes; // <--- NUEVO: Para la barra de almacenamiento

    @Column(name = "is_free_preview")
    private boolean isFreePreview;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id")
    private Section section;
}
