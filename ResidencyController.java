package ua.edu.knu.dormitory.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ua.edu.knu.dormitory.dto.CheckInRequestDto;
import ua.edu.knu.dormitory.model.Residency;
import ua.edu.knu.dormitory.service.ResidencyService;

import java.util.List;

@RestController
@RequestMapping("/api/residents")
@RequiredArgsConstructor
public class ResidencyController {
    private final ResidencyService residencyService;

    @GetMapping("/active")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Residency>> getActiveResidencies() {
        return ResponseEntity.ok(residencyService.getActiveResidencies());
    }

    @PostMapping("/check-in")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Residency> checkIn(@Valid @RequestBody CheckInRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(residencyService.checkInStudent(dto.studentId(), dto.roomId()));
    }

    @PostMapping("/check-out/{residencyId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Residency> checkOut(@PathVariable Long residencyId) {
        return ResponseEntity.ok(residencyService.checkOutStudent(residencyId));
    }
}
