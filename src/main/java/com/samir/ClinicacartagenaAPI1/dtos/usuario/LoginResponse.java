package com.samir.ClinicacartagenaAPI1.dtos.usuario;

public record LoginResponse(
        String token,
        String email,
        String rol) {}
