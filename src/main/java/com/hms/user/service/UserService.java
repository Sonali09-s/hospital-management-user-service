package com.hms.user.service;

import java.util.List;

import com.hms.user.dto.request.CreateUserRequest;
import com.hms.user.dto.request.UpdateUserRequest;
import com.hms.user.dto.response.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    void deleteUser(Long id);
    
    UserResponse updateUser(Long id, UpdateUserRequest request);

}