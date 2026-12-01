package ua.edu.knu.dormitory.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ua.edu.knu.dormitory.config.JwtService;
import ua.edu.knu.dormitory.dto.AuthRequestDto;
import ua.edu.knu.dormitory.dto.AuthResponseDto;
import ua.edu.knu.dormitory.dto.RegisterRequestDto;
import ua.edu.knu.dormitory.exception.ResourceConflictException;
import ua.edu.knu.dormitory.model.User;
import ua.edu.knu.dormitory.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponseDto login(AuthRequestDto dto) {
        User user = userRepo.findByEmail(dto.email())
                .orElseThrow(() -> new IllegalArgumentException("Невірний email або пароль"));
        if (!passwordEncoder.matches(dto.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Невірний email або пароль");
        }
        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return new AuthResponseDto(token, "ROLE_" + user.getRole(), user.getFullName(), jwtService.getExpirationSeconds());
    }

    public AuthResponseDto register(RegisterRequestDto dto) {
        if (userRepo.existsByEmail(dto.email())) {
            throw new ResourceConflictException("Користувач з таким email вже існує");
        }
        User user = new User();
        user.setFullName(dto.fullName());
        user.setEmail(dto.email());
        user.setPasswordHash(passwordEncoder.encode(dto.password()));
        user.setPhone(dto.phone());
        user.setRole(dto.role() != null ? dto.role() : "STUDENT");
        userRepo.save(user);

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return new AuthResponseDto(token, "ROLE_" + user.getRole(), user.getFullName(), jwtService.getExpirationSeconds());
    }
}
