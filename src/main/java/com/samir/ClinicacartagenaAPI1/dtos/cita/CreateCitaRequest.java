package com.samir.ClinicacartagenaAPI1.dtos.cita;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una citaDTO médica en la clínica")
public class CreateCitaRequest {

    @NotNull(message = "El Id del paciente no puede ser nulo")
    private Long pacienteId;

    @NotNull(message = "El Id del medico no puede ser nulo")
    private Long medicoId;

    @NotNull(message = "La fecha y hora de la cita no puede ser nula")
    @Future(message = "La fecha y hora de la cita debe ser en el futuro")
    private LocalDateTime fechaHora;

    @NotBlank(message = "El motivo de la cita no puede estar en blanco")
    private String motivoConsulta;

}
