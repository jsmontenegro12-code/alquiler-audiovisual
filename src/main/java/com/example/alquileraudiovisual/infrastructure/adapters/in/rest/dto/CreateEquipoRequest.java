package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateEquipoRequest {
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private BigDecimal precioDia;
    private Long categoriaId;
}