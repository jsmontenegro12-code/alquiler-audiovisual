package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

@Data
public class CreateClienteRequest {
    private String nombre;
    private String documento;
    private String telefono;
    private String email;
}