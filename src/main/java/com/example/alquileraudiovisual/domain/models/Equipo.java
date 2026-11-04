package com.example.alquileraudiovisual.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Equipo {
    private Long id;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private BigDecimal precioDia;
    private String estado; // 'DISPONIBLE', 'ALQUILADO', 'MANTENIMIENTO'
    private Long categoriaId;
    private Boolean activo;
}