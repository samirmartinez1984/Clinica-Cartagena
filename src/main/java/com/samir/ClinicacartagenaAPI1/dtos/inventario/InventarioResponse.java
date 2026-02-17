package com.samir.ClinicacartagenaAPI1.dtos.inventario;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO de respuesta para un item de inventario de la clínica")
public class InventarioResponse {
    private Long id;
    private String nombreMedicamento;
    private String presentacion;
    private Integer cantidadDisponible;
    private Integer cantidadMinima;
    private LocalDate fechaIngreso;
    private LocalDate fechaVencimiento;
    private String observaciones;

}
