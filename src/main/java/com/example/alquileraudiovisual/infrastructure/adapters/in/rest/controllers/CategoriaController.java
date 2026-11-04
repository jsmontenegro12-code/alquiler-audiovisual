package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.application.ports.in.CategoriaUseCase;
import com.example.alquileraudiovisual.domain.models.Categoria;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateCategoriaRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CategoriaResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers.CategoriaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaUseCase categoriaUseCase;
    private final CategoriaMapper categoriaMapper;

    @PostMapping
    public ResponseEntity<CategoriaResponse> crear(@RequestBody CreateCategoriaRequest request) {
        Categoria categoria = categoriaMapper.toDomain(request);
        Categoria creada = categoriaUseCase.crearCategoria(categoria);
        return new ResponseEntity<>(categoriaMapper.toResponse(creada), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listarActivas() {
        List<Categoria> categorias = categoriaUseCase.obtenerCategoriasActivas();
        return ResponseEntity.ok(categoriaMapper.toResponseList(categorias));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> obtenerPorId(@PathVariable Long id) {
        return categoriaUseCase.obtenerCategoriaPorId(id)
                .map(categoria -> ResponseEntity.ok(categoriaMapper.toResponse(categoria)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> actualizar(@PathVariable Long id, @RequestBody CreateCategoriaRequest request) {
        Categoria categoria = categoriaMapper.toDomain(request);
        Categoria actualizada = categoriaUseCase.actualizarCategoria(id, categoria);
        return ResponseEntity.ok(categoriaMapper.toResponse(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaUseCase.eliminarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}