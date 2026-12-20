package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "bus_route")
@Getter
@Setter
@NoArgsConstructor
public class BusRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "route_id")
    private Long id;

    @Column(name = "route_code", nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "origin", nullable = false, unique = true, length = 30)
    private String origin;

    @Column(name = "destination", nullable = false, unique = true, length = 30)
    private String destination;

    @Column(name = "fare_per_seat", nullable = false)
    private BigDecimal fare_per_seat;

    @Column(name = "route_active", nullable = false)
    private Boolean active;
}
