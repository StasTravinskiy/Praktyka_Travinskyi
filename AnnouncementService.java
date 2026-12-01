package ua.edu.knu.dormitory.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.knu.dormitory.model.Announcement;
import ua.edu.knu.dormitory.repository.AnnouncementRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementService {
    private final AnnouncementRepository announcementRepo;

    public List<Announcement> findAll() {
        return announcementRepo.findAllByOrderByPublishedAtDesc();
    }

    public Announcement create(Announcement announcement) {
        return announcementRepo.save(announcement);
    }
}
