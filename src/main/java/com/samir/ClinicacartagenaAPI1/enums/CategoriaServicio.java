package com.samir.ClinicacartagenaAPI1.enums;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Enumeración que define las categorías posibles para los servicios médicos ofrecidos.
 */
@Schema(description = "Categoría o tipo de servicio médico.")
public enum CategoriaServicio {
    @Schema(description = "Consultas médicas generales o especializadas.")
    CONSULTA_EXTERNA,

    @Schema(description = "Pruebas de análisis clínico y laboratorio.")
    EXAMEN_LABORATORIO,

    @Schema(description = "Procedimientos médicos, cirugías menores o intervenciones.")
    PROCEDIMIENTO
}
