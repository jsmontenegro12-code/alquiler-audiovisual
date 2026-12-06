package com.example.alquileraudiovisual.application.ports.out;

import com.example.alquileraudiovisual.domain.models.Alquiler;

import java.util.List;
import java.util.Optional;

public interface AlquilerRepository {
    Alquiler save(Alquiler alquiler);
    List<Alquiler> findActiveAlquileres();
    Optional<Alquiler> findAlquilerById(Long id);
}