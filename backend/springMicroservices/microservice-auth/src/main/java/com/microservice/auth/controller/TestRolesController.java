package com.microservice.auth.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestRolesController {

    @GetMapping("api/user/accessAdmin")
    @PreAuthorize("hasRole('ADMIN')")
    public String accessAdmin(){

        return "Hola, has  accedido con rol admin";
    }

    @GetMapping("api/user/accessTeacher")
    @PreAuthorize("hasRole('TEACHER')")
    public String accessTeacher(){

        return "Hola, has  accedido con rol teacher";
    }

    @GetMapping("api/user/accessStudent")
    @PreAuthorize("hasRole('STUDENT')")

    public String accessStudent(){

        return "Hola, has  accedido con rol student";
    }
}
