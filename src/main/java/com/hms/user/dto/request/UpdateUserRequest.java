package com.hms.user.dto.request;

import com.hms.user.enums.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @NotBlank
    private String username;

    @NotNull
    private Role role;

    private Boolean enabled;

}