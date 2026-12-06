package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers;

import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.AlquilerEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AlquilerEntityMapper {
    AlquilerEntity toEntity(Alquiler alquiler);
    Alquiler toDomain(AlquilerEntity entity);
    List<Alquiler> toDomainList(List<AlquilerEntity> entities);
}