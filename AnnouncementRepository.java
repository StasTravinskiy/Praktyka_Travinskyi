package ua.edu.knu.dormitory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.knu.dormitory.model.Announcement;
import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findAllByOrderByPublishedAtDesc();
}
