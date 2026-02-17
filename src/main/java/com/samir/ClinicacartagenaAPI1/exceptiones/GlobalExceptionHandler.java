package com.samir.ClinicacartagenaAPI1.exceptiones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

/**
 * Manejador de excepciones global para toda la aplicación.
 * Intercepta excepciones específicas y las convierte en respuestas HTTP estandarizadas.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja la excepción RecursoNoEncontradoExcepcion (404 Not Found).
     * Se lanza cuando una entidad (ej.: Paciente, Médico) no se encuentra en la base de datos.
     */
    @ExceptionHandler(RecursoNoEncontradoExcepcion.class)
    public ResponseEntity<ErrorDetails> handleRecursoNoEncontradoExcepcion(RecursoNoEncontradoExcepcion ex, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false) // Formato: "uri=/api/pacientes/99"
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja la excepción DatosInvalidosException (400 Bad Request).
     * Se lanza cuando los datos de entrada de una petición son inválidos (ej.: validación de negocio fallida).
     */
    @ExceptionHandler(DatosInvalidosException.class)
    public ResponseEntity<ErrorDetails> handleDatosInvalidosException(DatosInvalidosException ex, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja la excepción StockInsuficienteExcepcion (409 Conflict).
     * Se lanza cuando una operación no puede ser completada por un conflicto de estado, como falta de stock.
     */
    @ExceptionHandler(StockInsuficienteExcepcion.class)
    public ResponseEntity<ErrorDetails> handleStockInsuficienteExcepcion(StockInsuficienteExcepcion ex, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
    }

    /**
     * Manejado genérico para cualquier otra excepción no controlada (500 Internal Server Error).
     * Esto asegura que la API nunca exponga trazas de error completas al cliente.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                "Ocurrió un error interno en el servidor. Por favor, contacte al administrador.",
                request.getDescription(false)
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
