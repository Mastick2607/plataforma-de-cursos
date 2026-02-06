package com.microservice.auth.persistence;

import com.microservice.auth.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

   // @Query("select u from UserEntity u where u.username = ?1")
 //   Optional <UserEntity> getName(String username);




}
