package com.example.pos.repository;

import com.example.pos.entity.Bus;
import com.example.pos.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReserveRepository extends JpaRepository<Reservation, Long> {

    boolean existsByCode(String code);
}
