package com.microservice.auth.controller;

import com.microservice.auth.dto.RegisterRequest;
import com.microservice.auth.dto.UserResponse;
import com.microservice.auth.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

@Autowired
private UserServiceImpl userService;

@GetMapping("/hello")
public String hello(){

    return "Hello word not secured";
}


    @GetMapping("/hellosecured")
    @PreAuthorize("hasRole('ADMIN')")
    public String helloSecured(){

        return "Hello word secured";
    }

    @GetMapping("/all")
    public List<UserResponse> findAllUser(){

        return userService.findAll();
    }



    @GetMapping("/search/{id}")
    public UserResponse findById(@PathVariable Long id){

        return userService.findById(id);
    }

@PostMapping("/create")
//@PreAuthorize("hasRole('ADMIN')")
@PreAuthorize("hasAuthority('ROLE_ADMIN') or hasAuthority('ROLE_TEACHER')")
@ResponseStatus(HttpStatus.CREATED)
    public void saveUser(@Valid @RequestBody RegisterRequest request){

     userService.save(request);
}

    @GetMapping("/me")
    public String me() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Usuario: " + auth.getName());
        System.out.println("Authorities: " + auth.getAuthorities());
        return "Mira la consola 😁";
    }

@DeleteMapping("/delete")
    public void deleteById(@RequestParam String id){

    userService.deleteUser(Long.parseLong(id) );
}

}
