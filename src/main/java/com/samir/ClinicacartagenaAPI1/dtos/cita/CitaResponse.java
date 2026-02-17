package com.samir.ClinicacartagenaAPI1.dtos.cita;

import com.samir.ClinicacartagenaAPI1.enums.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una respuesta de una citaDTO médica en la clínica")

public class CitaResponse {
    private Long id;
    private LocalDateTime fechaHora;
    private String motivoConsulta;
    private String observaciones;
    private EstadoCita estado;

    // Datos aplanados en las relaciones
    private String nombrePaciente;
    private String nombreMedico;
    private Long historiaClinicaId;

}
