package ua.edu.knu.dormitory.dto;

import jakarta.validation.constraints.*;

public record RoomRequestDto(
    @NotBlank
    @Pattern(regexp = "^[0-9]{2,4}[A-Za-zА-Яа-я]?$", message = "Некоректний номер кімнати")
    String roomNumber,

    @NotNull @Min(1) @Max(9)
    Short floor,

    @NotNull @Min(1) @Max(4)
    Short capacity,

    String status
) {}
