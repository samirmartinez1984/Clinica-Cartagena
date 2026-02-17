package com.samir.ClinicacartagenaAPI1.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa el genero del paciente de la cita médica")
public enum Genero {
    MASCULINO,
    FEMENINO,
    OTROS
}
