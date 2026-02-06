package com.microservice.auth.service;

import com.microservice.auth.dto.RegisterRequest;
import com.microservice.auth.dto.UserResponse;
import com.microservice.auth.entity.ERole;
import com.microservice.auth.entity.RoleEntity;
import com.microservice.auth.entity.UserEntity;
import com.microservice.auth.exception.UserAlreadyExistsException;
import com.microservice.auth.exception.UserNotFoundException;
import com.microservice.auth.mapper.UserMapper;
import com.microservice.auth.persistence.RoleRepository;
import com.microservice.auth.persistence.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.microservice.shared.event.UserCreatedEvent;
import com.microservice.auth.producer.UserEventProducer;


import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;
    @Autowired
    private UserMapper userMapper;
   @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private UserEventProducer userEventProducer;

    @Override
    public UserResponse save(RegisterRequest request) {

       userRepository.findByUsername(request.getUsername())
                .ifPresent(c -> {
                    // Si Optional contiene un valor (el user ya existe), lanza la excepción.
                    throw new UserAlreadyExistsException("Ya existe alguien con el UserName: " + request.getUsername());
                });


      /*  Set<RoleEntity> roles = request.getRole().stream()
                .map(role->RoleEntity.builder()
                        .name(ERole.valueOf(role))
                        .build()
                )
                .collect(Collectors.toSet());*/


        Set<RoleEntity> roles = request.getRole().stream()
                .map(roleName -> roleRepository.findByName(ERole.valueOf(roleName))
                        .orElseThrow(() -> new RuntimeException("Error: Role " + roleName + " not found")))
                .collect(Collectors.toSet());



        // 1. VALIDACIÓN INICIAL DEL ROL
        if (request.getRole() == null || request.getRole().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El rol del usuario es obligatorio para el registro."
            );
        }

        UserEntity user = UserEntity.builder()
                .username(request.getUsername())
                .password( passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(roles)
                .build();

        UserEntity saveUser = userRepository.save(user);


        // 4. EXTRAER DATOS Y DISPARAR EVENTO DE KAFKA

        String userRole = request.getRole().iterator().next();
        Long userId = saveUser.getId();
        UserCreatedEvent event = UserCreatedEvent.builder()
                .userId(userId)
                .email(request.getEmail())
                .role(userRole)
                .name(request.getName())
                .lastName(request.getLastName())
           //     .courseId(request.getCourseId())
                .build();

        userEventProducer.sendUserCreatedEvent(event);

        return userMapper.toUserResponse(saveUser);


    }

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse findById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toUserResponse)
                .orElseThrow(UserNotFoundException::new);
    }


    @Override
    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "The user has been deleted with id "+id;
    }


}
