package com.priyanshujha.smartlearning.authentication.dto;

import java.util.UUID;

public record RegisterResponse(
        UUID userId,
        String username,
        String email,
        String firstName,
        String lastName,
        String status
) {
}