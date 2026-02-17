package com.samir.ClinicacartagenaAPI1.dtos.medico;

import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una respuesta de un médico desde el Bakend al frontend")

public class MedicoResponse {
    private Long id;
    private String nombre;
    private String especialidad;
    private String telefono;
    private String email;
    private Boolean activo;
    private String direccion;
    private TipoDocumento tipoDocumento;

}
