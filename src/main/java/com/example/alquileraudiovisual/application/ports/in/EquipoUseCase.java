package com.example.alquileraudiovisual.application.ports.in;

import com.example.alquileraudiovisual.domain.models.Equipo;

import java.util.List;
import java.util.Optional;

public interface EquipoUseCase {
    Equipo crearEquipo(Equipo equipo);
    List<Equipo> obtenerEquiposActivos();
    Optional<Equipo> obtenerEquipoPorId(Long id);
    List<Equipo> obtenerEquiposPorCategoria(Long categoriaId);
    Equipo actualizarEquipo(Long id, Equipo equipo);
    void eliminarEquipo(Long id);
}