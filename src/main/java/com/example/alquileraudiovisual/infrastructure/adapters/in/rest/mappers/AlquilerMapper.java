package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers;

import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.AlquilerResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateAlquilerRequest;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AlquilerMapper {
    Alquiler toDomain(CreateAlquilerRequest request);
    AlquilerResponse toResponse(Alquiler alquiler);
    List<AlquilerResponse> toResponseList(List<Alquiler> alquileres);
}