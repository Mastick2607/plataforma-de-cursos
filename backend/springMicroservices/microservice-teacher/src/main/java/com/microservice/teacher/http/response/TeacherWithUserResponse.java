package com.microservice.teacher.http.response;

import com.microservice.teacher.controller.dto.UserDTO;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TeacherWithUserResponse {

    private String name;
    private String lastName;
    private String email;
    private Long userId;
    private UserDTO user;
}
