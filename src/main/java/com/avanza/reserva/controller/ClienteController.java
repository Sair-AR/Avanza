package com.avanza.reserva.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.avanza.reserva.model.*;
import com.avanza.reserva.repository.RutaRepository;
import com.avanza.reserva.repository.ViajeRepository;

@Controller
public class ClienteController {

    @Autowired
    private ViajeRepository viajeRepo;
    
    @Autowired
    private RutaRepository rutaRepo;

    // Página de Inicio
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("rutas", rutaRepo.findAll());
        return "usuario/index";
    }

    // Buscar viajes
    @GetMapping("/buscar")
    public String buscarViajes(@RequestParam("origen") String origen, 
                               @RequestParam("destino") String destino, 
                               Model model) {
        // Buscamos viajes que coincidan con la ruta elegida
        List<Viaje> resultados = viajeRepo.findByRutaOrigenAndRutaDestino(origen, destino);
        model.addAttribute("viajes", resultados);
        return "usuario/resultados";
    }
}