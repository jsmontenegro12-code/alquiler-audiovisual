package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.application.ports.in.ClienteUseCase;
import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.CreateClienteRequest;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.ClienteResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers.ClienteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteUseCase clienteUseCase;
    private final ClienteMapper clienteMapper;

    @PostMapping
    public ResponseEntity<ClienteResponse> crear(@RequestBody CreateClienteRequest request) {
        Cliente cliente = clienteMapper.toDomain(request);
        Cliente creado = clienteUseCase.crearCliente(cliente);
        return new ResponseEntity<>(clienteMapper.toResponse(creado), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listarActivos() {
        List<Cliente> clientes = clienteUseCase.obtenerClientesActivos();
        return ResponseEntity.ok(clienteMapper.toResponseList(clientes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> obtenerPorId(@PathVariable Long id) {
        return clienteUseCase.obtenerClientePorId(id)
                .map(cliente -> ResponseEntity.ok(clienteMapper.toResponse(cliente)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizar(@PathVariable Long id, @RequestBody CreateClienteRequest request) {
        Cliente cliente = clienteMapper.toDomain(request);
        Cliente actualizado = clienteUseCase.actualizarCliente(id, cliente);
        return ResponseEntity.ok(clienteMapper.toResponse(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteUseCase.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}