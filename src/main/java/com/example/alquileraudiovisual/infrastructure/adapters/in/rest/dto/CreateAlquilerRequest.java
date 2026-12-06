package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateAlquilerRequest {

    @NotNull(message = "El id de cliente es obligatorio")
    @Positive(message = "El id de cliente debe ser válido")
    private Long clienteId;

    @NotNull(message = "El id de equipo es obligatorio")
    @Positive(message = "El id de equipo debe ser válido")
    private Long equipoId;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @FutureOrPresent(message = "La fecha de inicio no puede ser pasada")
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    @FutureOrPresent(message = "La fecha de fin no puede ser pasada")
    private LocalDate fechaFin;
}