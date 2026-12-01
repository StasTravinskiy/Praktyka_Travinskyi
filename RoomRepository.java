package ua.edu.knu.dormitory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.knu.dormitory.model.Room;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    boolean existsByRoomNumber(String roomNumber);
    List<Room> findByStatus(String status);
}
