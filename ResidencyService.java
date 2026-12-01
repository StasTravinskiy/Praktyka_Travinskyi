package ua.edu.knu.dormitory.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.knu.dormitory.exception.ResourceConflictException;
import ua.edu.knu.dormitory.model.Residency;
import ua.edu.knu.dormitory.model.Room;
import ua.edu.knu.dormitory.model.User;
import ua.edu.knu.dormitory.repository.ResidencyRepository;
import ua.edu.knu.dormitory.repository.RoomRepository;
import ua.edu.knu.dormitory.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResidencyService {
    private final ResidencyRepository residencyRepo;
    private final RoomRepository roomRepo;
    private final UserRepository userRepo;

    public List<Residency> getActiveResidencies() {
        return residencyRepo.findByIsActiveTrue();
    }

    @Transactional
    public Residency checkInStudent(Long studentId, Long roomId) {
        Room room = roomRepo.findById(roomId)
                .orElseThrow(() -> new EntityNotFoundException("Кімнату не знайдено"));
        User student = userRepo.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Студента не знайдено"));

        long occupied = residencyRepo.countByRoomAndIsActiveTrue(room);
        if (occupied >= room.getCapacity()) {
            throw new ResourceConflictException(
                    "У кімнаті " + room.getRoomNumber() + " немає вільних ліжко-місць");
        }

        Residency residency = new Residency(student, room, LocalDate.now(), true);
        if (occupied + 1 == room.getCapacity()) {
            room.setStatus("OCCUPIED");
            roomRepo.save(room);
        }
        return residencyRepo.save(residency);
    }

    @Transactional
    public Residency checkOutStudent(Long residencyId) {
        Residency residency = residencyRepo.findById(residencyId)
                .orElseThrow(() -> new EntityNotFoundException("Запис про поселення не знайдено"));
        residency.setActive(false);
        residency.setCheckOutDate(LocalDate.now());

        Room room = residency.getRoom();
        if ("OCCUPIED".equals(room.getStatus())) {
            room.setStatus("AVAILABLE");
            roomRepo.save(room);
        }
        return residencyRepo.save(residency);
    }
}
