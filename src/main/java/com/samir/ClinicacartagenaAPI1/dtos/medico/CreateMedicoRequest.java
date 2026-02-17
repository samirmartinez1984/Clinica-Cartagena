package com.samir.ClinicacartagenaAPI1.dtos.medico;

import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa los datos que un cliente debe enviar en una request para crear un medico")
public class CreateMedicoRequest {

    @NotBlank(message = "El nombre del médico no puede estar en blanco")
    private String nombre;
    @NotBlank(message = "La especialidad del médico no puede estar en blanco")
    private String especialidad;
    @NotBlank(message = "El teléfono del médico no puede estar en blanco")
    private String telefono;
    @Email(message = "El email del médico no es válido")
    private String email;
    @NotBlank(message = "El documento del médico no puede estar en blanco")
    private String documento;
    @NotNull(message = "El tipo documento del médico no puede ser nulo")
    private TipoDocumento tipoDocumento;
}
