package com.hms.user.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.user.dto.request.CreateUserRequest;
import com.hms.user.dto.request.UpdateUserRequest;
import com.hms.user.dto.response.UserResponse;
import com.hms.user.entity.User;
import com.hms.user.execption.ResourceNotFoundException;
import com.hms.user.execption.UserAlreadyExistsException;
import com.hms.user.mapper.UserMapper;
import com.hms.user.repository.UserRepository;
import com.hms.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists.");
        }

        User user = mapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));


        user = userRepository.save(user);

        return mapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        return mapper.toResponse(user);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        userRepository.delete(user);
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {

        // Check if user exists
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id : " + id));

        // Check if username is already used by another user
        userRepository.findByUsername(request.getUsername())
                .ifPresent(existingUser -> {
                    if (!existingUser.getId().equals(id)) {
                        throw new UserAlreadyExistsException("Username already exists.");
                    }
                });

        // Update fields
        user.setUsername(request.getUsername());
        user.setRole(request.getRole());
        user.setEnabled(request.getEnabled());

        // Save updated user
        User updatedUser = userRepository.save(user);

        // Return response
        return mapper.toResponse(updatedUser);
    }

}