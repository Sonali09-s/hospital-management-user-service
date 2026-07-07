package com.hms.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.user.dto.request.UpdateUserRequest;
import com.hms.user.dto.response.UserResponse;
import com.hms.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
//    UserResponse updateUser(Long id, UpdateUserRequest request);
}