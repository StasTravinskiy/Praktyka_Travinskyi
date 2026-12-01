package ua.edu.knu.dormitory.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inventory_items")
@Getter @Setter @NoArgsConstructor
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "item_name", nullable = false, length = 100)
    private String itemName;

    @Column(name = "inventory_number", unique = true, nullable = false, length = 50)
    private String inventoryNumber;

    @Column(nullable = false, length = 30)
    private String condition = "GOOD";
}
