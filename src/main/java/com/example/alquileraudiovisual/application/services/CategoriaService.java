package com.example.alquileraudiovisual.application.services;

import com.example.alquileraudiovisual.application.ports.in.CategoriaUseCase;
import com.example.alquileraudiovisual.application.ports.out.CategoriaRepository;
import com.example.alquileraudiovisual.domain.models.Categoria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriaService implements CategoriaUseCase {

    private final CategoriaRepository categoriaRepository;

    @Override
    public Categoria crearCategoria(Categoria categoria) {
        categoria.setActivo(true);
        return categoriaRepository.save(categoria);
    }

    @Override
    public List<Categoria> obtenerCategoriasActivas() {
        return categoriaRepository.findActiveCategorias();
    }

    @Override
    public Optional<Categoria> obtenerCategoriaPorId(Long id) {
        return categoriaRepository.findCategoriaById(id);
    }

    @Override
    public Categoria actualizarCategoria(Long id, Categoria categoria) {
        return categoriaRepository.findCategoriaById(id)
                .map(existente -> {
                    existente.setNombre(categoria.getNombre());
                    existente.setDescripcion(categoria.getDescripcion());
                    return categoriaRepository.save(existente);
                })
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + id));
    }

    @Override
    public void eliminarCategoria(Long id) {
        categoriaRepository.findCategoriaById(id).ifPresent(categoria -> {
            categoria.setActivo(false);
            categoriaRepository.save(categoria);
        });
    }
}