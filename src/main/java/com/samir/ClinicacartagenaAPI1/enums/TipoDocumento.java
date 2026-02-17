package com.samir.ClinicacartagenaAPI1.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa el tipo de documento del paciente de la cita médica")
public enum TipoDocumento {
    CC,
    TI,
    PASAPORTE
}
