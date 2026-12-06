package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateEquipoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @NotBlank(message = "El número de serie es obligatorio")
    private String numeroSerie;

    @NotNull(message = "El precio por día es obligatorio")
    @Positive(message = "El precio por día debe ser mayor a cero")
    private BigDecimal precioDia;

    @NotNull(message = "El id de categoría es obligatorio")
    @Positive(message = "El id de categoría debe ser válido")
    private Long categoriaId;
}