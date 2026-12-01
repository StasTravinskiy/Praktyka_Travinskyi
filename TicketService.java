package ua.edu.knu.dormitory.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.knu.dormitory.dto.TicketRequestDto;
import ua.edu.knu.dormitory.model.MaintenanceTicket;
import ua.edu.knu.dormitory.model.Room;
import ua.edu.knu.dormitory.model.User;
import ua.edu.knu.dormitory.repository.RoomRepository;
import ua.edu.knu.dormitory.repository.TicketRepository;
import ua.edu.knu.dormitory.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepo;
    private final RoomRepository roomRepo;
    private final UserRepository userRepo;

    public List<MaintenanceTicket> findAll() {
        return ticketRepo.findAll();
    }

    public MaintenanceTicket create(TicketRequestDto dto) {
        Room room = roomRepo.findById(dto.roomId())
                .orElseThrow(() -> new EntityNotFoundException("Кімнату не знайдено"));
        User student = userRepo.findById(dto.studentId())
                .orElseThrow(() -> new EntityNotFoundException("Студента не знайдено"));

        MaintenanceTicket ticket = new MaintenanceTicket();
        ticket.setRoom(room);
        ticket.setStudent(student);
        ticket.setCategory(dto.category());
        ticket.setDescription(dto.description());
        ticket.setStatus("NEW");
        return ticketRepo.save(ticket);
    }

    public MaintenanceTicket updateStatus(Long ticketId, String status) {
        MaintenanceTicket ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Заявку не знайдено"));
        ticket.setStatus(status);
        if ("COMPLETED".equals(status)) {
            ticket.setResolvedAt(LocalDateTime.now());
        }
        return ticketRepo.save(ticket);
    }
}
