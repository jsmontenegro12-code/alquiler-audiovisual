package com.example.alquileraudiovisual.application.ports.out;

import com.example.alquileraudiovisual.domain.models.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {
    Categoria save(Categoria categoria);
    List<Categoria> findActiveCategorias();
    Optional<Categoria> findCategoriaById(Long id);
}