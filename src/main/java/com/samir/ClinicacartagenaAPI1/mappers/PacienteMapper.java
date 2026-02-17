package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.paciente.CreatePacienteRequest;
import com.samir.ClinicacartagenaAPI1.dtos.paciente.PacienteResponse;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Mapper para convertir entre DTO y entidades relacionadas con Paciente.
 * Maneja la lógica de conversión tanto para la entidad Paciente como para su Usuario asociado.
 */
@Component
public class PacienteMapper {

    /**
     * Convierte un DTO de creación a una entidad Paciente.
     * IMPORTANTE: Este método NO crea el Usuario asociado.
     *
     * @param request El DTO con los datos del paciente.
     * @return Una entidad Paciente, lista para ser asociada a un Usuario.
     */
    public Paciente toPacienteEntity(CreatePacienteRequest request) {
        return Paciente.builder()
                .nombre(request.getNombre())
                .documento(request.getDocumento())
                .fechaNacimiento(request.getFechaNacimiento())
                .telefono(request.getTelefono())
                .email(request.getEmail())
                .sexo(request.getSexo())
                .fechaRegistro(LocalDateTime.now())
                .activo(true)
                .build();
    }

    /**
     * Convierte un DTO de creación a una entidad Usuario.
     * Hashea la contraseña y asigna el rol de PACIENTE por defecto.
     *
     * @param request El DTO con los datos del usuario (email, contraseña).
     * @param passwordEncoder El encoder para hashear la contraseña.
     * @return Una entidad Usuario, lista para ser persistida.
     */
    public Usuario toUsuarioEntity(CreatePacienteRequest request, PasswordEncoder passwordEncoder) {
        return Usuario.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .activo(true)
                .build();
    }

    /**
     * Convierte una entidad Paciente a un DTO de respuesta.
     *
     * @param paciente La entidad Paciente a convertir.
     * @return Un DTO PacienteResponse con los datos formateados.
     */
    public PacienteResponse toPacienteResponse(Paciente paciente){
        return PacienteResponse.builder()
                .id(paciente.getId())
                .nombre(paciente.getNombre())
                .documento(paciente.getDocumento())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .telefono(paciente.getTelefono())
                .email(paciente.getEmail())
                .direccion(paciente.getDireccion())
                .fechaRegistro(paciente.getFechaRegistro())
                .activo(paciente.getActivo())
                .sexo(paciente.getSexo())
                .tipoDocumento(paciente.getTipoDocumento())
                .build();
    }
}
