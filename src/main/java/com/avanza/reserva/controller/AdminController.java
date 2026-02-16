package com.avanza.reserva.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.avanza.reserva.model.*;
import com.avanza.reserva.repository.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private BusRepository busRepo;
    @Autowired private RutaRepository rutaRepo;
    @Autowired private ViajeRepository viajeRepo;
    @Autowired private ReservaRepository reservaRepo;

    // --- DASHBOARD ---
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Usamos .count() y .findAll() asegurándonos de que no devuelvan error si está vacío
        model.addAttribute("totalBuses", busRepo.count());
        model.addAttribute("totalRutas", rutaRepo.count());
        model.addAttribute("totalReservas", reservaRepo.count());
        
        // IMPORTANTE: Estos nombres deben coincidir con los del HTML
        model.addAttribute("viajes", viajeRepo.findAll());
        model.addAttribute("busesDisponibles", busRepo.findAll());
        model.addAttribute("rutasDisponibles", rutaRepo.findAll());
        
        return "admin/dashboard";
    }
    // --- GESTIÓN DE BUSES ---
    @GetMapping("/buses")
    public String listarBuses(Model model) {
        model.addAttribute("buses", busRepo.findAll());
        return "admin/buses";
    }

    @PostMapping("/buses/guardar")
    public String guardarBus(@ModelAttribute Bus bus) {
        busRepo.save(bus);
        return "redirect:/admin/buses";
    }

    // --- GESTIÓN DE RUTAS ---
    @GetMapping("/rutas")
    public String listarRutas(Model model) {
        model.addAttribute("rutas", rutaRepo.findAll());
        model.addAttribute("nuevaRuta", new Ruta());
        return "admin/rutas";
    }

    @PostMapping("/rutas/guardar")
    public String guardarRuta(@ModelAttribute Ruta ruta) {
        rutaRepo.save(ruta);
        return "redirect:/admin/rutas";
    }

    // --- GESTIÓN DE VIAJES ---
    @GetMapping("/viajes/nuevo")
    public String formularioViaje(Model model) {
        model.addAttribute("viaje", new Viaje());
        model.addAttribute("buses", busRepo.findAll());
        model.addAttribute("rutas", rutaRepo.findAll());
        return "admin/form-viaje";
    }

    @PostMapping("/viajes/guardar")
    public String guardarViaje(@ModelAttribute Viaje viaje) {
        viajeRepo.save(viaje);
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/rutas/eliminar/{id}")
    public String eliminarRuta(@PathVariable("id") Integer id) {
        try {
            // .deleteById es el método estándar de JPA
        	rutaRepo.deleteById(id); 
            return "redirect:/admin/rutas";
        } catch (Exception e) {
            // Si la ruta está en uso por un viaje, entrará aquí
            return "redirect:/admin/rutas?error=en_uso";
        }
    }
    @GetMapping("/viajes/eliminar/{id}")
    public String eliminarViaje(@PathVariable("id") Integer id) {
        try {
            viajeRepo.deleteById(id);
            return "redirect:/admin/dashboard?success=viaje_eliminado";
        } catch (Exception e) {
            return "redirect:/admin/dashboard?error=no_se_pudo_eliminar";
        }
    }
}