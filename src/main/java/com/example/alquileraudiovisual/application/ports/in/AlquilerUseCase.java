package com.example.alquileraudiovisual.application.ports.in;

import com.example.alquileraudiovisual.domain.models.Alquiler;

import java.util.List;
import java.util.Optional;

public interface AlquilerUseCase {
    Alquiler crearAlquiler(Alquiler alquiler);
    List<Alquiler> obtenerAlquileresActivos();
    Optional<Alquiler> obtenerAlquilerPorId(Long id);
    Alquiler registrarDevolucion(Long id);
    Alquiler cancelarAlquiler(Long id);
}