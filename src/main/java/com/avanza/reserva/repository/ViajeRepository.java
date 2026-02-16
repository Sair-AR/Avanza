package com.avanza.reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.avanza.reserva.model.Viaje;

@Repository
public interface ViajeRepository extends JpaRepository<Viaje, Integer> {
}