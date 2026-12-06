package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.application.ports.in.AlquilerUseCase;
import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.AlquilerResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateAlquilerRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers.AlquilerMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/alquileres")
@RequiredArgsConstructor
public class AlquilerController {

    private final AlquilerUseCase alquilerUseCase;
    private final AlquilerMapper alquilerMapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    public ResponseEntity<AlquilerResponse> crear(@Valid @RequestBody CreateAlquilerRequest request) {
        Alquiler creado = alquilerUseCase.crearAlquiler(alquilerMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(alquilerMapper.toResponse(creado));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    public ResponseEntity<List<AlquilerResponse>> listarActivos() {
        List<Alquiler> alquileres = alquilerUseCase.obtenerAlquileresActivos();
        return ResponseEntity.ok(alquilerMapper.toResponseList(alquileres));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    public ResponseEntity<AlquilerResponse> obtenerPorId(@PathVariable Long id) {
        return alquilerUseCase.obtenerAlquilerPorId(id)
                .map(alquiler -> ResponseEntity.ok(alquilerMapper.toResponse(alquiler)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/devolver")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AlquilerResponse> devolver(@PathVariable Long id) {
        Alquiler devuelto = alquilerUseCase.registrarDevolucion(id);
        return ResponseEntity.ok(alquilerMapper.toResponse(devuelto));
    }

    @PutMapping("/{id}/cancelar")
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    public ResponseEntity<AlquilerResponse> cancelar(@PathVariable Long id) {
        Alquiler cancelado = alquilerUseCase.cancelarAlquiler(id);
        return ResponseEntity.ok(alquilerMapper.toResponse(cancelado));
    }
}