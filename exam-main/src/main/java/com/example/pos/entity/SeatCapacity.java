package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "seat_capacity")
@Getter
@Setter
@NoArgsConstructor
public class SeatCapacity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "capacity_id")
    private Long id;

    @Column(name = "capacity_code", nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "capacity_name", nullable = false)
    private String name;

    @Column(name = "total_seat_capacity", nullable = false, length = 5)
    private Integer total_seats;
}
