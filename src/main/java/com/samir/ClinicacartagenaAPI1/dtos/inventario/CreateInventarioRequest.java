package com.samir.ClinicacartagenaAPI1.dtos.inventario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa el inventario de medicamentos de la clínica en la clínica")
public class CreateInventarioRequest {

    @NotBlank(message = "El nombre del medicamento no puede estar en blanco")
    private String nombreMedicamento;

    @NotNull(message = "La cantidad mínima no puede ser nula")
    private Integer cantidadMinima;

    @NotNull(message = "La cantidad disponible no puede ser nula")
    private Integer cantidadDisponible;

    @NotBlank(message = "La presentación del medicamento no puede estar en blanco")
    private String presentacion;

    @NotNull(message = "La fecha de vencimiento no puede ser nula")
    private LocalDate fechaVencimiento;

    @NotNull(message = "La fecha de ingreso no puede ser nula")
    private LocalDate fechaIngreso;

    private String observaciones;
}
