package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers;

import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateClienteRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.ClienteResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    Cliente toDomain(CreateClienteRequest request);
    ClienteResponse toResponse(Cliente cliente);
    List<ClienteResponse> toResponseList(List<Cliente> clientes);
}