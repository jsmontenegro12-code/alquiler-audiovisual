package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers;

import com.example.alquileraudiovisual.domain.models.Categoria;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.CategoriaEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaEntityMapper {
    CategoriaEntity toEntity(Categoria categoria);
    Categoria toDomain(CategoriaEntity entity);
    List<Categoria> toDomainList(List<CategoriaEntity> entities);
}