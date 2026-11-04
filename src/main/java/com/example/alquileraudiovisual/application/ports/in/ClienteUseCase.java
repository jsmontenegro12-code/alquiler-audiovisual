package com.example.alquileraudiovisual.application.ports.in;

import com.example.alquileraudiovisual.domain.models.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteUseCase {
    Cliente crearCliente(Cliente cliente);
    List<Cliente> obtenerClientesActivos();
    Optional<Cliente> obtenerClientePorId(Long id);
    Cliente actualizarCliente(Long id, Cliente cliente);
    void eliminarCliente(Long id);
}