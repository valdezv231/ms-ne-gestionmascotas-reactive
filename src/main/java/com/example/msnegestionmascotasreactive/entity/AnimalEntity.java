package com.example.msnegestionmascotasreactive.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table("animales")
public class AnimalEntity {

    @Id
    private UUID id;

    private String nombre;
    private Especie especie;
    private Integer edad;
    private Double peso;
    private Estado estado;
    private LocalDate fechaIngreso;

    @Builder.Default
    private Boolean deleted = false;
}
