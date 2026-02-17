package com.samir.ClinicacartagenaAPI1.exceptiones;

public class DatosInvalidosException extends RuntimeException{
    public DatosInvalidosException(String mensaje){
        super(mensaje);

    }
}
