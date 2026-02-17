package com.samir.ClinicacartagenaAPI1.dtos.paciente;

import com.samir.ClinicacartagenaAPI1.enums.Genero;
import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO de respuesta desde el backend de una consulta de paciente. GET")
@Builder
public class PacienteResponse {

    private Long id;
    private String nombre;
    private String documento;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDateTime fechaRegistro;
    private Boolean activo;
    private TipoDocumento tipoDocumento;
    private Genero sexo;

}
