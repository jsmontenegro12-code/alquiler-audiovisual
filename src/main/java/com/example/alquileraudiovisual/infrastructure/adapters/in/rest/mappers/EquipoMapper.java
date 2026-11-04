package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers;

import com.example.alquileraudiovisual.domain.models.Equipo;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateEquipoRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.EquipoResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipoMapper {
    Equipo toDomain(CreateEquipoRequest request);
    EquipoResponse toResponse(Equipo equipo);
    List<EquipoResponse> toResponseList(List<Equipo> equipos);
}