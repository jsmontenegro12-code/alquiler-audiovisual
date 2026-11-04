package com.example.alquileraudiovisual.application.ports.out;

import com.example.alquileraudiovisual.domain.models.Equipo;

import java.util.List;
import java.util.Optional;

public interface EquipoRepository {
    Equipo save(Equipo equipo);
    List<Equipo> findActiveEquipos();
    Optional<Equipo> findEquipoById(Long id);
    List<Equipo> findByCategoriaId(Long categoriaId);
}