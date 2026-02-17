package com.samir.ClinicacartagenaAPI1.dtos.paciente;

import com.samir.ClinicacartagenaAPI1.enums.Genero;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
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
@Schema(description = "DTO para crear un paciente de la clínica ")
public class CreatePacienteRequest {

    @NotBlank(message = "el nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "el documento no puede estar vacío")
    private String documento;

    @NotNull(message = "la fecha de nacimiento no puede estar nula")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "el email no puede estar vacío")
    @Email(message = "el email debe ser válido")
    private String email;

    private String telefono;
    private String password;
    private Genero sexo; // MASCULINO, FEMENINO, OTRO.
}