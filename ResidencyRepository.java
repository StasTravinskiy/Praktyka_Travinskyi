package ua.edu.knu.dormitory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.knu.dormitory.model.Residency;
import ua.edu.knu.dormitory.model.Room;
import java.util.List;

public interface ResidencyRepository extends JpaRepository<Residency, Long> {
    long countByRoomAndIsActiveTrue(Room room);
    List<Residency> findByIsActiveTrue();
}
