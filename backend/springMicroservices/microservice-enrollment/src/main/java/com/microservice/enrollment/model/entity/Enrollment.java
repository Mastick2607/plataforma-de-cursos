package com.microservice.enrollment.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Builder
@Table(name = "enrollments")
@AllArgsConstructor
@NoArgsConstructor
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El eventId no puede estar vacío")
    @Column(name = "event_id", nullable = false, length = 100)
    private String eventId;

    @NotNull(message = "El courseId no puede ser nulo")
    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @NotNull(message = "El userId no puede ser nulo")
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull(message = "La fecha de inscripción no puede ser nula")
    @Column(name = "enrollment_date", nullable = false)
    private LocalDateTime enrollmentDate;

    @Enumerated(EnumType.STRING) // Indica a JPA que guarde "ACTIVE", "CANCELED", etc.
    @Column(name = "status", nullable = false)
    private EnrollmentStatus status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
