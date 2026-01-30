package com.example.msnegestionmascotasreactive.dto;

import com.example.msnegestionmascotasreactive.entity.Especie;
import com.example.msnegestionmascotasreactive.entity.Estado;

import java.time.LocalDate;
import java.util.UUID;

public record AnimalResponse(
        UUID id,
        String nombre,
        Especie especie,
        Integer edad,
        Double peso,
        Estado estado,
        LocalDate fechaIngreso
){}
