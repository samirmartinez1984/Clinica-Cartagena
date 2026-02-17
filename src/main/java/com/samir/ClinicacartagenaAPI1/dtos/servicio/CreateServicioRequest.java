package com.samir.ClinicacartagenaAPI1.dtos.servicio;

import com.samir.ClinicacartagenaAPI1.enums.CategoriaServicio;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO utilizado para crear o actualizar un servicio médico en el catálogo.
 * Contiene la información descriptiva y financiera del servicio.
 */
@Schema(description = "Datos requeridos para registrar un nuevo servicio médico.")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateServicioRequest {

    @NotBlank(message = "El nombre del servicio es obligatorio.")
    @Schema(description = "Nombre comercial del servicio médico.", example = "Consulta General")
    private String nombreServicio;

    @NotBlank(message = "La descripción del servicio es obligatoria.")
    @Schema(description = "Detalle de lo que incluye el servicio.", example = "Evaluación médica básica presencial.")
    private String descripcion;

    @NotNull(message = "El precio del servicio es obligatorio.")
    @Min(value = 0, message = "El precio no puede ser negativo.")
    @Schema(description = "Costo unitario del servicio.", example = "50.00")
    private Double precio;

    @NotNull(message = "La categoría es obligatoria.")
    @Schema(description = "Clasificación del servicio (CONSULTA_EXTERNA, EXAMEN_LABORATORIO, etc.).", example = "CONSULTA_EXTERNA")
    private CategoriaServicio categoria;

}
