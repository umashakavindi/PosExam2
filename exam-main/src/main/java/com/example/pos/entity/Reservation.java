package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

    @Column(name = "travel_date", nullable = false)
    private LocalDateTime travelDate;

    @Column(name = "passenger_full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "passenger_mobile_number", nullable = false, unique = true)
    private Integer mobileNumber;

    @Column(name = "passenger email", length = 50)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status;

    @Column(name = "reserved_at", nullable = false, updatable = false)
    private LocalDateTime reservedAt;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;

    @Column(name = "confirmed_at", nullable = false, updatable = false)
    private LocalDateTime confirmedAt;

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        reservedAt = now;
        expiresAt = now;
        confirmedAt = now;
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fare_per_seat", nullable = false)
    private BusRoute fare_per_seat;

    @Column(name = "total_amount", nullable = false, length = 30)
    private BigDecimal totalAmount;


}
