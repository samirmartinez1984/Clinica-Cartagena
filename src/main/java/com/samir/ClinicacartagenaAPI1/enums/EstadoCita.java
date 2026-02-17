package com.samir.ClinicacartagenaAPI1.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa el estado de la cita médica")
public enum EstadoCita {
    PROGRAMADA,
    CANCELADA,
    COMPLETADA
}
