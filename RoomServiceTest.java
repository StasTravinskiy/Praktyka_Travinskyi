package ua.edu.knu.dormitory.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.edu.knu.dormitory.dto.RoomRequestDto;
import ua.edu.knu.dormitory.exception.ResourceConflictException;
import ua.edu.knu.dormitory.repository.RoomRepository;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock private RoomRepository roomRepo;
    @InjectMocks private RoomService roomService;

    @Test
    void create_WhenRoomNumberExists_ThrowsConflictException() {
        RoomRequestDto dto = new RoomRequestDto("305", (short) 3, (short) 2, "AVAILABLE");
        when(roomRepo.existsByRoomNumber("305")).thenReturn(true);

        assertThrows(ResourceConflictException.class, () -> roomService.create(dto));
    }
}
