package ua.edu.knu.dormitory.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.edu.knu.dormitory.exception.ResourceConflictException;
import ua.edu.knu.dormitory.model.Residency;
import ua.edu.knu.dormitory.model.Room;
import ua.edu.knu.dormitory.model.User;
import ua.edu.knu.dormitory.repository.ResidencyRepository;
import ua.edu.knu.dormitory.repository.RoomRepository;
import ua.edu.knu.dormitory.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResidencyServiceTest {

    @Mock private ResidencyRepository residencyRepo;
    @Mock private RoomRepository roomRepo;
    @Mock private UserRepository userRepo;

    @InjectMocks private ResidencyService residencyService;

    @Test
    void checkInStudent_WhenRoomIsFull_ThrowsConflictException() {
        Room room = new Room();
        room.setRoomId(2L);
        room.setRoomNumber("305");
        room.setCapacity((short) 2);

        User student = new User();
        student.setUserId(4L);

        when(roomRepo.findById(2L)).thenReturn(Optional.of(room));
        when(userRepo.findById(4L)).thenReturn(Optional.of(student));
        when(residencyRepo.countByRoomAndIsActiveTrue(room)).thenReturn(2L);

        assertThrows(ResourceConflictException.class,
                () -> residencyService.checkInStudent(4L, 2L));
        verify(residencyRepo, never()).save(any());
    }

    @Test
    void checkInStudent_WhenLastBedTaken_MarksRoomOccupied() {
        Room room = new Room();
        room.setRoomId(1L);
        room.setRoomNumber("204");
        room.setCapacity((short) 2);
        room.setStatus("AVAILABLE");

        User student = new User();
        student.setUserId(4L);

        when(roomRepo.findById(1L)).thenReturn(Optional.of(room));
        when(userRepo.findById(4L)).thenReturn(Optional.of(student));
        when(residencyRepo.countByRoomAndIsActiveTrue(room)).thenReturn(1L);
        when(residencyRepo.save(any(Residency.class))).thenAnswer(i -> i.getArgument(0));

        Residency result = residencyService.checkInStudent(4L, 1L);

        assertNotNull(result);
        assertEquals("OCCUPIED", room.getStatus());
        verify(roomRepo).save(room);
    }
}
