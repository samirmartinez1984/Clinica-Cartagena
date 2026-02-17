package com.samir.ClinicacartagenaAPI1.dtos.medico;

import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;

public record RegisterMedicoRequest(
        String nombre,
        String especialidad,
        String telefono,
        String email,
        TipoDocumento tipoDocumento,
        String documento,
        String password) {}
