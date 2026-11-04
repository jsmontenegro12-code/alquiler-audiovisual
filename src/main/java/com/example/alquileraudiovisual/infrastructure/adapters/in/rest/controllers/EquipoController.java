package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    // Ruta pública o abierta para listar equipos (protegida por el token JWT general)
    @GetMapping
    public ResponseEntity<?> listarEquipos() {
        // Aquí va tu lógica para retornar los equipos
        return ResponseEntity.ok("Listado de equipos desde la base de datos");
    }

    // Ruta protegida exclusiva para administradores con ROLE_ADMIN
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> crearEquipo(@RequestBody Object request) {
        // Aquí va tu lógica para registrar el equipo
        return ResponseEntity.status(201).body("Equipo creado exitosamente");
    }
}