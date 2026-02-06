package com.microservice.teacher.client;



import com.microservice.teacher.controller.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msvc-auth", url = "localhost:8080/api/user")
public interface UserClient {

    @GetMapping("/search/{id}")
    UserDTO getUserById(@PathVariable Long id);
}
