package com.avanza.reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.avanza.reserva.model.Pasajero;



@Repository
public interface PasajeroRepository extends JpaRepository<Pasajero, Integer> {
}