package com.example.msnegestionmascotasreactive.repository;

import com.example.msnegestionmascotasreactive.entity.AnimalEntity;
import com.example.msnegestionmascotasreactive.entity.Especie;
import com.example.msnegestionmascotasreactive.entity.Estado;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface AnimalRepository extends ReactiveCrudRepository<AnimalEntity, UUID> {

    @Query("""
    SELECT * FROM animales
    WHERE deleted = false
    AND (:especie IS NULL OR especie = :especie)
    AND (:estado IS NULL OR estado = :estado)
    """)
    Flux<AnimalEntity> filtrar(
            Especie especie,
            Estado estado
    );
}
