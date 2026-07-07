package com.hms.user.dto.response;

import com.hms.user.enums.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String username;

    private Role role;

    private Boolean enabled;

}