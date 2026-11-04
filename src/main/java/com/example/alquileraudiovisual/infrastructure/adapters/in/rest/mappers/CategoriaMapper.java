package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers;

import com.example.alquileraudiovisual.domain.models.Categoria;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateCategoriaRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CategoriaResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    Categoria toDomain(CreateCategoriaRequest request);
    CategoriaResponse toResponse(Categoria categoria);
    List<CategoriaResponse> toResponseList(List<Categoria> categorias);
}