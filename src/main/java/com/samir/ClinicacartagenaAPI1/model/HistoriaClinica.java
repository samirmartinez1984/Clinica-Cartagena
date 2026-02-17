package com.samir.ClinicacartagenaAPI1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una entrada en la historia clínica de un paciente.
 * Cada entrada corresponde a una cita y contiene el diagnóstico, tratamiento y notas del médico.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una entrada en la historia clínica de un paciente.")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincrement de la entrada de la historia clínica.", example = "1")
    private Long id;

    @Schema(description = "Diagnóstico determinado por el médico durante la consulta.")
    @Column(nullable = false)
    private String diagnostico;

    @Schema(description = "Tratamiento recomendado por el médico.")
    private String tratamiento;

    @Schema(description = "Notas médicas adicionales, observaciones o evolución del paciente.")
    private String notasMedicas;

    @Schema(description = "Fecha y hora en que se registró esta entrada en la historia clínica.")
    private LocalDateTime fechaRegistro;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cita_id", nullable = false, unique = true)
    @Schema(description = "La cita que originó esta entrada en la historia clínica.")
    private Cita cita;

    @OneToMany(mappedBy = "historiaClinica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Receta> recetas = new ArrayList<>();

}
