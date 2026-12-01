package ua.edu.knu.dormitory.dto;

public record AuthResponseDto(
    String token,
    String role,
    String fullName,
    long expiresIn
) {}
