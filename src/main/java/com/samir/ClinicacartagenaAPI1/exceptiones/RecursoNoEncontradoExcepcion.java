package com.samir.ClinicacartagenaAPI1.exceptiones;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Exception para cuando no se encuentra un recurso")
public class RecursoNoEncontradoExcepcion extends RuntimeException{
    public RecursoNoEncontradoExcepcion(String mensaje){
        super(mensaje);
    }

}
