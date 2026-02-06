package com.microservice.course.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Builder
@Table(name = "courses")
@AllArgsConstructor
@NoArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(name = "id_teacher")
    private Long idTeacher;

    private String description;
    private BigDecimal price;
    private String currency;

    private Boolean isPublished = true;

    private String category;
    private String level;

    private Integer totalDurationMinutes;
    private Integer lessonsCount;


    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC") // El Gateway/Frontend recibirá las secciones en orden
    private List<Section> sections = new ArrayList<>();

    /**
     * MÉTODO HELPER para Secciones
     */
    public void addSection(Section section) {
        if (sections == null) sections = new ArrayList<>();
        sections.add(section);
        section.setCourse(this); // Sincroniza el "hijo" con este "padre"
    }

    @Column(name = "created_at")
    // Opcional: Usar @PrePersist para garantizar la creación automática de la fecha
    private Instant createdAt = Instant.now();

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;


}
