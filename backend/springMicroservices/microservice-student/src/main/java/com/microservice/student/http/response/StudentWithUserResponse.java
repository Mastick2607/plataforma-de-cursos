package com.microservice.student.http.response;


import com.microservice.student.controller.dto.UserDTO;
import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentWithUserResponse {

    private String name;
    private String lastName;
    private String email;
   // private Long courseId;
    private Long userId;
    private UserDTO user;
}
