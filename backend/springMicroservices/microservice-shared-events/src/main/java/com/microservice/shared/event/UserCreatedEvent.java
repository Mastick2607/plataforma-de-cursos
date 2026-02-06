package com.microservice.shared.event;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreatedEvent {

    @Positive
    private Long userId; // El ID creado en el microservicio Auth

    @NotBlank
    @Email
    private String email;

    private String role;

    private LocalDateTime timestamp = LocalDateTime.now();

    // --- Datos de Perfil (Propiedad de Student/Teacher) ---
    @NotBlank
    private String name;

    @NotBlank
    private String lastName;

 //   @Positive
//    private Long courseId; // Usado por el microservicio Student

}
