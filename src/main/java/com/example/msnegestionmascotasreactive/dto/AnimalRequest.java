package com.example.msnegestionmascotasreactive.dto;

import com.example.msnegestionmascotasreactive.entity.Especie;
import com.example.msnegestionmascotasreactive.entity.Estado;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record AnimalRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @NotNull(message = "La especie es obligatoria")
        Especie especie,

        @Min(value = 0, message = "La edad no puede ser negativa")
        Integer edad,

        @Positive(message = "El peso debe ser mayor a 0")
        Double peso,

        Estado estado,

        @PastOrPresent(message = "La fecha de ingreso no puede ser futura")
        LocalDate fechaIngreso
) {
}
