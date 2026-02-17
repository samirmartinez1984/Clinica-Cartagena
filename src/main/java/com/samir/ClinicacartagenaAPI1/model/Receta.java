package com.samir.ClinicacartagenaAPI1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una receta o prescripción médica.
 * Una receta agrupa uno o más medicamentos o tratamientos (DetalleReceta)
 * prescritos a un paciente en el contexto de una HistoriaClinica.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una prescripción médica que agrupa los medicamentos recetados.")
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único auto incremental de la receta.", example = "1")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "historia_clinica_id", nullable = false)
    @Schema(description = "La historia clínica a la que está asociada esta receta.")
    private HistoriaClinica historiaClinica;

    @OneToMany(mappedBy = "receta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleReceta> detalles = new ArrayList<>();


}