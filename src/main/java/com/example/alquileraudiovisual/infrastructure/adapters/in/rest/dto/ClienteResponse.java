package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

@Data
public class ClienteResponse {
    private Long id;
    private String nombre;
    private String documento;
    private String telefono;
    private String email;
    private Boolean activo;
}