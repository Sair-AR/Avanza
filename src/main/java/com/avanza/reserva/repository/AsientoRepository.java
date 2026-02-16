package com.avanza.reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.avanza.reserva.model.Asiento;

@Repository
public interface AsientoRepository extends JpaRepository<Asiento, Integer> {
}