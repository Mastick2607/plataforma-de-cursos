package com.microservice.auth.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Set;

@Data
public class RegisterRequest {
    @NotBlank(message = "Username is mandatory")
    @Size(min =4, message = "The Username must be at least 4 characters long.")
    private String username;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is mandatory")
    @Size(min =4, message = "The password must be at least 4 characters long.")
    private String password;

    //@NotBlank(message = "Role is mandatory")
    private Set<String>  role;

    // Campos de Perfil de Student/Teacher (Datos para el evento)
    @NotBlank
    private String name;

    @NotBlank
    private String lastName;

//    @NotNull
//    @Positive
//    private Long courseId;

   /* @NotNull
    @Positive
    private Long userId;


    */
}
