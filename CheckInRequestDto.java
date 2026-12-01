package ua.edu.knu.dormitory.dto;

import jakarta.validation.constraints.NotNull;

public record CheckInRequestDto(
    @NotNull Long studentId,
    @NotNull Long roomId
) {}
