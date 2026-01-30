package com.example.msnegestionmascotasreactive.service;

import com.example.msnegestionmascotasreactive.dto.AnimalRequest;
import com.example.msnegestionmascotasreactive.dto.AnimalResponse;
import com.example.msnegestionmascotasreactive.entity.AnimalEntity;
import com.example.msnegestionmascotasreactive.entity.Especie;
import com.example.msnegestionmascotasreactive.entity.Estado;
import com.example.msnegestionmascotasreactive.mapper.AnimalMapper;
import com.example.msnegestionmascotasreactive.repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository repository;

    @Override
    public Mono<AnimalResponse> crear(Mono<AnimalRequest> request) {
        return request
                .doOnNext(dto->
                        log.info("Creando animal nombre={}, especie={}",
                                dto.nombre(), dto.especie()))
                .map(AnimalMapper::toEntity)
                .flatMap(repository::save)
                .doOnSuccess(entity ->
                        log.info("Animal creado con id={}", entity.getId()))
                .map(AnimalMapper::toResponse);
    }

    @Override
    public Mono<AnimalResponse> obtenerPorId(UUID id) {
        return repository.findById(id)
                .doOnSubscribe(s ->
                        log.info("Buscando animal por id={}", id)
                )
                .filter(animal -> !Boolean.TRUE.equals(animal.getDeleted()))
                .switchIfEmpty(Mono.error(
                        new RuntimeException("Animal no encontrado")
                ))
                .doOnSuccess(animal ->
                        log.info("Animal encontrado id={}", animal.getId())
                )
                .map(AnimalMapper::toResponse);
    }

    @Override
    public Flux<AnimalResponse> listar(Especie especie, Estado estado) {
        log.info(
                "Listando animales con filtros [especie={}, estado={}]",
                especie, estado
        );

        return repository.filtrar(especie, estado)
                .doOnSubscribe(s ->
                        log.info("Consulta de animales iniciada")
                )
                .doOnComplete(() ->
                        log.info("Consulta de animales finalizada")
                )
                .map(AnimalMapper::toResponse);
    }

    @Override
    public Mono<AnimalResponse> actualizar(UUID id) {
        return null;
    }

    @Override
    public Mono<Void> eliminar(UUID id) {
        return repository.findById(id)
                .doOnSubscribe(s ->
                        log.info("Eliminando (soft delete) animal id={}", id)
                )
                .filter(animal -> !Boolean.TRUE.equals(animal.getDeleted()))
                .switchIfEmpty(Mono.error(
                        new RuntimeException("Animal no encontrado")
                ))
                .flatMap(animal -> {
                    animal.setDeleted(true);
                    return repository.save(animal);
                })
                .doOnSuccess(v ->
                        log.info("Animal marcado como eliminado id={}", id)
                )
                .then();
    }
}
