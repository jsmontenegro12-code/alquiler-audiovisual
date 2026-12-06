package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import com.example.alquileraudiovisual.domain.enums.EstadoAlquiler;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class AlquilerResponse {
    private Long id;
    private Long clienteId;
    private Long equipoId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaDevolucionReal;
    private BigDecimal total;
    private EstadoAlquiler estado;
    private Boolean activo;
}