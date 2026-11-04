package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers;

import com.example.alquileraudiovisual.domain.models.Equipo;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.EquipoEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipoEntityMapper {
    EquipoEntity toEntity(Equipo equipo);
    Equipo toDomain(EquipoEntity entity);
    List<Equipo> toDomainList(List<EquipoEntity> entities);
}