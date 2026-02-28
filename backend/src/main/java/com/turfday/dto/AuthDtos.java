package com.turfday.dto;

import com.turfday.enums.Role;
import jakarta.validation.constraints.*;

public class AuthDtos {
    public record RegisterRequest(
            @NotBlank String username,
            @NotBlank String name,
            @Email String email,
            @Size(min = 8) String password,
            Role role
    ) {}

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}

    public record ForgotPasswordRequest(@Email String email) {}

    public record ResetPasswordRequest(@NotBlank String token, @Size(min = 8) String newPassword) {}

    public record JwtResponse(String token, String username, Role role) {}
}
