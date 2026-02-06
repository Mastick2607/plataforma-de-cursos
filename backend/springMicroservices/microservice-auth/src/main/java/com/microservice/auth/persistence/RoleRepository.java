package com.microservice.auth.persistence;

import com.microservice.auth.entity.ERole;
import com.microservice.auth.entity.RoleEntity;
import com.microservice.auth.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository  extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByName(ERole name);

}
