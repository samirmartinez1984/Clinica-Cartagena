package com.samir.ClinicacartagenaAPI1.dtos.historiaClinica;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa un DTO para transmitir datos entre capas de la aplicación")
public class CreateHistoriaClinicaRequest {

    @NotBlank(message = "El diagnóstico no puede estar en blanco")
    private String diagnostico;

    @NotBlank(message = "El tratamiento no puede estar en blanco")
    private String tratamiento;

    private String notasMedicas;
    @NotNull(message = "El ID de la cita no puede ser nulo")
    private Long citaId;

}
