package com.samir.ClinicacartagenaAPI1.dtos.servicio;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de respuesta que representa un servicio médico del catálogo.
 * Se utiliza para enviar la información de los servicios al cliente (Frontend).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Información detallada de un servicio médico disponible.")
public class ServicioResponse {

    @Schema(description = "ID único del servicio.", example = "1")
    private Long id;

    @Schema(description = "Nombre del servicio.", example = "Consulta General")
    private String nombreServicio;

    @Schema(description = "Descripción detallada del servicio.", example = "Evaluación médica básica presencial.")
    private String descripcion;

    @Schema(description = "Precio unitario del servicio.", example = "50.00")
    private Double precio;

    @Schema(description = "Categoría del servicio en formato texto.", example = "CONSULTA_EXTERNA")
    private String categoria;

    @Schema(description = "Indica si el servicio está activo y disponible para la venta.", example = "true")
    private Boolean activo;

}
