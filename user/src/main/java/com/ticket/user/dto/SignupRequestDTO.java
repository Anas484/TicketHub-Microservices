package com.ticket.user.dto;

import com.ticket.user.models.Roles;

public record SignupRequestDTO(
        String username,
        String password,
        Roles roles
) {
}
