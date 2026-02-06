package com.microservice.auth.dto;

import com.microservice.auth.entity.RoleEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Builder;
import lombok.Getter;

import java.util.Set;

@Getter
@Builder
public class UserResponse {

    private String username;
    private String email;
    private String password;
    private Set<RoleEntity> role;
}
