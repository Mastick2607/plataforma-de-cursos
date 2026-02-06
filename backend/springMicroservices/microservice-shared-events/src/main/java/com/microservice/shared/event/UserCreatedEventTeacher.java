package com.microservice.shared.event;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreatedEventTeacher {

    @NotBlank
    @Email
    private String email;

    private String role;

    // --- Datos de Perfil (Propiedad de Teacher) ---
    @NotBlank
    private String name;

    @NotBlank
    private String lastName;

}
