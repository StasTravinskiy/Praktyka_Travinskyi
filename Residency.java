package ua.edu.knu.dormitory.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "residencies")
@Getter @Setter @NoArgsConstructor
public class Residency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "residency_id")
    private Long residencyId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;

    @Column(name = "check_out_date")
    private LocalDate checkOutDate;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    public Residency(User student, Room room, LocalDate checkInDate, boolean isActive) {
        this.student = student;
        this.room = room;
        this.checkInDate = checkInDate;
        this.isActive = isActive;
    }
}
