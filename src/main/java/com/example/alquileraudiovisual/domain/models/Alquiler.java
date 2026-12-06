package com.example.alquileraudiovisual.domain.models;

import com.example.alquileraudiovisual.domain.enums.EstadoAlquiler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Alquiler {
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