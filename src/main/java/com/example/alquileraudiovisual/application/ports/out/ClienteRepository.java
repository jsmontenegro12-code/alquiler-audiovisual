package com.example.alquileraudiovisual.application.ports.out;

import com.example.alquileraudiovisual.domain.models.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    Cliente save(Cliente cliente);
    List<Cliente> findActive();
    Optional<Cliente> findById(Long id);
}