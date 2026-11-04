package com.example.alquileraudiovisual.application.ports.in;

import com.example.alquileraudiovisual.domain.models.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaUseCase {
    Categoria crearCategoria(Categoria categoria);
    List<Categoria> obtenerCategoriasActivas();
    Optional<Categoria> obtenerCategoriaPorId(Long id);
    Categoria actualizarCategoria(Long id, Categoria categoria);
    void eliminarCategoria(Long id);
}