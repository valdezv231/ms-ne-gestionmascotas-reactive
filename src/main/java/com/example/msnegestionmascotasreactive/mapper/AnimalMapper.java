package com.example.msnegestionmascotasreactive.mapper;

import com.example.msnegestionmascotasreactive.dto.AnimalRequest;
import com.example.msnegestionmascotasreactive.dto.AnimalResponse;
import com.example.msnegestionmascotasreactive.entity.AnimalEntity;
import com.example.msnegestionmascotasreactive.entity.Estado;

import java.time.LocalDate;
import java.util.UUID;

public class AnimalMapper {

    private AnimalMapper() {}

    public static AnimalEntity toEntity(AnimalRequest dto) {
        return AnimalEntity.builder()
                .id(UUID.randomUUID())
                .nombre(dto.nombre())
                .especie(dto.especie())
                .edad(dto.edad())
                .peso(dto.peso())
                .estado(Estado.DISPONIBLE)
                .fechaIngreso(LocalDate.now())
                .deleted(false)
                .build();
    }

    public static AnimalResponse toResponse(AnimalEntity entity) {
        return new AnimalResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getEspecie(),
                entity.getEdad(),
                entity.getPeso(),
                entity.getEstado(),
                entity.getFechaIngreso()
        );
    }
}