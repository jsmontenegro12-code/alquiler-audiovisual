package com.example.alquileraudiovisual.application.services;

import com.example.alquileraudiovisual.application.ports.in.ClienteUseCase;
import com.example.alquileraudiovisual.application.ports.out.ClienteRepository;
import com.example.alquileraudiovisual.domain.models.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService implements ClienteUseCase {

    private final ClienteRepository clienteRepository;

    @Override
    public Cliente crearCliente(Cliente cliente) {
        cliente.setActivo(true);
        return clienteRepository.save(cliente);
    }

    @Override
    public List<Cliente> obtenerClientesActivos() {
        return clienteRepository.findActive();
    }

    @Override
    public Optional<Cliente> obtenerClientePorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente actualizarCliente(Long id, Cliente cliente) {
        return clienteRepository.findById(id)
                .map(existente -> {
                    existente.setNombre(cliente.getNombre());
                    existente.setTelefono(cliente.getTelefono());
                    existente.setEmail(cliente.getEmail());
                    return clienteRepository.save(existente);
                })
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }

    @Override
    public void eliminarCliente(Long id) {
        clienteRepository.findById(id).ifPresent(cliente -> {
            cliente.setActivo(false);
            clienteRepository.save(cliente);
        });
    }
}