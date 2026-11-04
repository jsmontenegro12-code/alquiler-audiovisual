package com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.mappers;

import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.ClienteEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteEntityMapper {
    ClienteEntity toEntity(Cliente cliente);
    Cliente toDomain(ClienteEntity entity);
    List<Cliente> toDomainList(List<ClienteEntity> entities);
}