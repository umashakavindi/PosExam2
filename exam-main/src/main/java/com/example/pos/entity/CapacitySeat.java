package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "capacity_seat")
@Getter
@Setter
@NoArgsConstructor
public class CapacitySeat {
    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "capacity_id", nullable = false)
    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "seat_number", nullable = false, unique = true)
    private Integer seatNumber;
}
