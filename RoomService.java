package ua.edu.knu.dormitory.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.knu.dormitory.dto.RoomRequestDto;
import ua.edu.knu.dormitory.exception.ResourceConflictException;
import ua.edu.knu.dormitory.model.Room;
import ua.edu.knu.dormitory.repository.RoomRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepo;

    public List<Room> findAll() {
        return roomRepo.findAll();
    }

    public Room create(RoomRequestDto dto) {
        if (roomRepo.existsByRoomNumber(dto.roomNumber())) {
            throw new ResourceConflictException("Кімната " + dto.roomNumber() + " вже існує");
        }
        Room room = new Room();
        room.setRoomNumber(dto.roomNumber());
        room.setFloor(dto.floor());
        room.setCapacity(dto.capacity());
        room.setStatus(dto.status() != null ? dto.status() : "AVAILABLE");
        return roomRepo.save(room);
    }

    public void deleteById(Long id) {
        if (!roomRepo.existsById(id)) {
            throw new EntityNotFoundException("Кімнату з ID " + id + " не знайдено");
        }
        roomRepo.deleteById(id);
    }
}
