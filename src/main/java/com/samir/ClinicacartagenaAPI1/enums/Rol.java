package com.samir.ClinicacartagenaAPI1.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa el rol del usuario")
public enum Rol {
    ADMIN,
    MEDICO,
    RECEPCIONISTA,
    PACIENTE
}
