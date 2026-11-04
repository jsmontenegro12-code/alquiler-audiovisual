package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

@Data
public class CategoriaResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private Boolean activo;
}