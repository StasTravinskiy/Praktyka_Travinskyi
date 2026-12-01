package ua.edu.knu.dormitory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TicketRequestDto(
    @NotNull Long roomId,
    @NotNull Long studentId,
    @NotBlank String category,
    @NotBlank String description
) {}
