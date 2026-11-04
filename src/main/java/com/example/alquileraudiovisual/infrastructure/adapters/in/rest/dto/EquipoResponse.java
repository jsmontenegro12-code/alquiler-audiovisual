package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class EquipoResponse {
    private Long id;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private BigDecimal precioDia;
    private String estado;
    private Long categoriaId;
    private Boolean activo;
}