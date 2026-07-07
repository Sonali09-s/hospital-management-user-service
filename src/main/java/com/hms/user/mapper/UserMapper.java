package com.hms.user.mapper;

import org.springframework.stereotype.Component;

import com.hms.user.dto.request.CreateUserRequest;
import com.hms.user.dto.response.UserResponse;
import com.hms.user.entity.User;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());

        user.setRole(request.getRole());
        user.setEnabled(true);

        return user;
    }

    public UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .build();
    }

}