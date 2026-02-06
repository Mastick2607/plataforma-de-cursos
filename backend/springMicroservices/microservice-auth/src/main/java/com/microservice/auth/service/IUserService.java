package com.microservice.auth.service;

import com.microservice.auth.dto.RegisterRequest;
import com.microservice.auth.dto.UserResponse;

import java.util.List;

public interface IUserService {
    List<UserResponse> findAll();
    UserResponse save(RegisterRequest request);
UserResponse findById(Long id);
String deleteUser(Long id );

}
