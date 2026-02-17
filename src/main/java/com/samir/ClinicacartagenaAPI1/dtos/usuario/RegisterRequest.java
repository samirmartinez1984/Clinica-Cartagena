package com.samir.ClinicacartagenaAPI1.dtos.usuario;

import com.samir.ClinicacartagenaAPI1.enums.Genero;
import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;

import java.time.LocalDate;

public record RegisterRequest(
        String nombre,
        String documento,
        String telefono,
        String direccion,
        TipoDocumento tipoDocumento,
        LocalDate fechaNacimiento,
        Genero sexo,
        String email,
        String password){}


