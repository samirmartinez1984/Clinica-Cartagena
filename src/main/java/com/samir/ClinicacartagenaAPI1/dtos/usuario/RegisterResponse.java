package com.samir.ClinicacartagenaAPI1.dtos.usuario;

import java.time.LocalDateTime;

public record RegisterResponse(
        Long id,
        String nombre,
        String email,
        String rol,
        LocalDateTime fechaCreacion) {}
