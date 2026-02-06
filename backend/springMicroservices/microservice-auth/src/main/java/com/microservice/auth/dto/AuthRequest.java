package com.microservice.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequest {

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email")
    private  String email;

    @NotBlank(message = "Password is mandatory")
    private String password;


}

