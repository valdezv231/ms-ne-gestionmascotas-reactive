package com.example.msnegestionmascotasreactive.service;

import com.example.msnegestionmascotasreactive.dto.AnimalRequest;
import com.example.msnegestionmascotasreactive.dto.AnimalResponse;
import com.example.msnegestionmascotasreactive.entity.Especie;
import com.example.msnegestionmascotasreactive.entity.Estado;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AnimalService {

    Mono<AnimalResponse>crear(Mono<AnimalRequest>request);


    Mono<AnimalResponse> obtenerPorId(UUID id);

    Flux<AnimalResponse> listar(
            Especie especie,
            Estado estado
    );

    Mono<AnimalResponse> actualizar(
            UUID id
    );

    Mono<Void> eliminar(UUID id);


}
