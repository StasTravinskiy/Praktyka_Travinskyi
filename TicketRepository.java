package ua.edu.knu.dormitory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.knu.dormitory.model.MaintenanceTicket;
import java.util.List;

public interface TicketRepository extends JpaRepository<MaintenanceTicket, Long> {
    List<MaintenanceTicket> findByStatusNot(String status);
    List<MaintenanceTicket> findByStudentUserId(Long studentId);
}
