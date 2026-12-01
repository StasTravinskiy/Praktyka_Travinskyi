package ua.edu.knu.dormitory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.knu.dormitory.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
