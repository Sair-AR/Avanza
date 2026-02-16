package com.avanza.reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.avanza.reserva.model.Bus;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {
}