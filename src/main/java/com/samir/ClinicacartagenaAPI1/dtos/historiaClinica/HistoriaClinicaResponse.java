package com.samir.ClinicacartagenaAPI1.dtos.historiaClinica;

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
@Schema(description = "Representa una respuesta de una historia clínica en la clínica")
public class HistoriaClinicaResponse {

    private Long id;
    private String diagnostico;
    private String tratamiento;
    private String notasMedicas;
    private LocalDateTime fechaRegistro;
    private Long citaId;

}
