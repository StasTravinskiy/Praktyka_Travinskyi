package ua.edu.knu.dormitory.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequestDto(
    @NotBlank String fullName,
    @NotBlank @Email String email,
    @NotBlank @Size(min = 6, max = 64) String password,
    String phone,
    String role
) {}
