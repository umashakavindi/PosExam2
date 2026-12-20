package com.example.pos.repository;

import com.example.pos.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Long> {

    boolean existsByCode(String code);
}
