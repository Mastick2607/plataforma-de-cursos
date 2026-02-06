package com.microservice.auth;

import com.microservice.auth.entity.ERole;
import com.microservice.auth.entity.RoleEntity;
import com.microservice.auth.entity.UserEntity;
import com.microservice.auth.persistence.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroserviceAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceAuthApplication.class, args);
	}


	@Autowired
	PasswordEncoder passwordEncoder;

    @Autowired
    UserRepository userRepository;

	@Bean
	CommandLineRunner init(){

		 return  args ->{

             UserEntity userEntity = UserEntity.builder()
                     .email("marlondev1234@gmail.com")
                     .username("marlon_dev12")
                     .password(passwordEncoder.encode("1234"))
                     .role(Set.of(RoleEntity.builder()
                                     .name(ERole.valueOf(ERole.ADMIN.name()))
                             .build()))
                     .build();

             UserEntity userEntity2 = UserEntity.builder()
                     .email("pepe@gmail.com")
                     .username("pepe_dev")
                     .password(passwordEncoder.encode("1234"))
                     .role(Set.of(RoleEntity.builder()
                             .name(ERole.valueOf(ERole.STUDENT.name()))
                             .build()))
                     .build();

             UserEntity userEntity3 = UserEntity.builder()
                     .email("marta@gmail.com")
                     .username("marta_dev")
                     .password(passwordEncoder.encode("1234"))
                     .role(Set.of(RoleEntity.builder()
                             .name(ERole.valueOf(ERole.TEACHER.name()))
                             .build()))
                     .build();

             userRepository.save(userEntity);
             userRepository.save(userEntity2);
             userRepository.save(userEntity3);
         };
	}
}
