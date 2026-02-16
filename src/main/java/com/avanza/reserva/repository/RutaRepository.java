package com.avanza.reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.avanza.reserva.model.Ruta;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Integer> {
}