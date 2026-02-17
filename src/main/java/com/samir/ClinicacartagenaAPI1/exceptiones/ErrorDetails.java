package com.samir.ClinicacartagenaAPI1.exceptiones;

import java.time.LocalDateTime;

/**
 * DTO estándar para representar los detalles de una respuesta de error de la API.
 */

public class ErrorDetails {
    private LocalDateTime timestamp;
    private String message;
    private String details;

    public ErrorDetails(LocalDateTime timestamp, String message, String details) {
        this.timestamp = timestamp;
        this.message = message;
        this.details = details;
    }

    // Getters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getDetails() {
        return details;
    }

}

