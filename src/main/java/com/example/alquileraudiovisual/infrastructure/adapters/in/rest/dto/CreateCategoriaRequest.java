package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

@Data
public class CreateCategoriaRequest {
    private String nombre;
    private String descripcion;
}