package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reserved_seat")
@Getter
@Setter
@NoArgsConstructor
public class ReservedSeat {

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id",nullable = false)
    @Column(name = "reservation")
    private Integer reservation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seat_number", nullable = false)
    private SeatCapacity seatNumber;
}
