package com.ticket.user.dto;

public record SignupResponseDTO(
        Long id,
        String username,
        com.ticket.user.models.Roles roles) {
}
