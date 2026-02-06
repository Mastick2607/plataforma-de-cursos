package com.microservice.auth.mapper;

import com.microservice.auth.dto.UserResponse;
import com.microservice.auth.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface UserMapper {

    UserResponse toUserResponse (UserEntity user);

}
