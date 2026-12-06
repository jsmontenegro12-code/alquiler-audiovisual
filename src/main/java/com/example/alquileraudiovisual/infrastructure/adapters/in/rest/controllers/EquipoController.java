package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.application.ports.in.EquipoUseCase;
import com.example.alquileraudiovisual.domain.models.Equipo;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateEquipoRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.EquipoResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers.EquipoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/equipos")
@RequiredArgsConstructor
public class EquipoController {

    private final EquipoUseCase equipoUseCase;
    private final EquipoMapper equipoMapper;

    @GetMapping
    public ResponseEntity<List<EquipoResponse>> listarEquipos() {
        List<Equipo> equipos = equipoUseCase.obtenerEquiposActivos();
        return ResponseEntity.ok(equipoMapper.toResponseList(equipos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipoResponse> obtenerPorId(@PathVariable Long id) {
        return equipoUseCase.obtenerEquipoPorId(id)
                .map(equipo -> ResponseEntity.ok(equipoMapper.toResponse(equipo)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<EquipoResponse>> listarPorCategoria(@PathVariable Long categoriaId) {
        List<Equipo> equipos = equipoUseCase.obtenerEquiposPorCategoria(categoriaId);
        return ResponseEntity.ok(equipoMapper.toResponseList(equipos));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EquipoResponse> crearEquipo(@Valid @RequestBody CreateEquipoRequest request) {
        Equipo creado = equipoUseCase.crearEquipo(equipoMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoMapper.toResponse(creado));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EquipoResponse> actualizarEquipo(@PathVariable Long id,
                                                           @Valid @RequestBody CreateEquipoRequest request) {
        Equipo actualizado = equipoUseCase.actualizarEquipo(id, equipoMapper.toDomain(request));
        return ResponseEntity.ok(equipoMapper.toResponse(actualizado));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminarEquipo(@PathVariable Long id) {
        equipoUseCase.eliminarEquipo(id);
        return ResponseEntity.noContent().build();
    }
}