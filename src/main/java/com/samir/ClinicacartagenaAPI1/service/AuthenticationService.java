package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.config.JwtService;
import com.samir.ClinicacartagenaAPI1.dtos.medico.MedicoResponse;
import com.samir.ClinicacartagenaAPI1.dtos.medico.RegisterMedicoRequest;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.LoginRequest;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.LoginResponse;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.RegisterRequest;
import com.samir.ClinicacartagenaAPI1.enums.Rol;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.model.Medico;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.model.Usuario;
import com.samir.ClinicacartagenaAPI1.repository.MedicoRepository;
import com.samir.ClinicacartagenaAPI1.repository.PacienteRepository;
import com.samir.ClinicacartagenaAPI1.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Servicio encargado de la lógica de autenticación y registro de usuarios.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final MedicoRepository medicoRepository;

    /**
     * Procesa la solicitud de inicio de sesión de un usuario.
     *
     * @param loginRequest DTO con las credenciales del usuario (email y contraseña).
     * @return Un DTO LoginResponse que contiene el token JWT, el email y el rol del usuario.
     * @throws RecursoNoEncontradoExcepcion si el usuario no es encontrado.
     * @throws org.springframework.security.authentication.BadCredentialsException si las credenciales son inválidas.
     */
    public LoginResponse login(LoginRequest loginRequest){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()));
        Usuario usuario = usuarioRepository.findByEmail(loginRequest.email())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado"));
        // Generar token JWT
        String token = jwtService.generateToken(usuario);

        // Devolver respuesta con token y rol del usuario
        return new LoginResponse(token, usuario.getEmail(), usuario.getRol().name());
    }

    /**
     * Registra un nuevo paciente en el sistema, creando una cuenta de usuario asociada.
     * Asigna el rol PACIENTE por defecto y válida la unicidad del email.
     *
     * @param registerRequest DTO con los datos de registro del paciente y su cuenta de usuario.
     * @return Un DTO LoginResponse que contiene el token JWT, el email y el rol del nuevo usuario/paciente.
     * @throws DatosInvalidosException si el email ya está registrado.
     */
    @Transactional
    public LoginResponse registerPaciente(RegisterRequest registerRequest){

        // Validar que el email no esté ya en uso.
        if (usuarioRepository.findByEmail(registerRequest.email()).isPresent()) {
            throw new DatosInvalidosException("El email ya está registrado.");
        }

        // 1. Crear usuario con rol PACIENTE.
        Usuario usuario = Usuario.builder()
                .email(registerRequest.email())
                .password(passwordEncoder.encode(registerRequest.password()))
                .activo(true)
                .rol(Rol.PACIENTE) // <-- ¡ASIGNACIÓN CORRECTA DEL ROL!
                .build();
        usuarioRepository.save(usuario);

        // 2. Crear paciente asociado al usuario.
        Paciente paciente = Paciente.builder()
                .nombre(registerRequest.nombre())
                .documento(registerRequest.documento())
                .telefono(registerRequest.telefono())
                .direccion(registerRequest.direccion())
                .tipoDocumento(registerRequest.tipoDocumento())
                .fechaNacimiento(registerRequest.fechaNacimiento())
                .email(registerRequest.email())
                .fechaRegistro(LocalDateTime.now())
                .sexo(registerRequest.sexo())
                .activo(true)
                .usuario(usuario) // Establecer la relación bidireccional
                .build();
        pacienteRepository.save(paciente);

        // Relación inversa.
        usuario.setPaciente(paciente);

        // 3. Generar token JWT
        String token = jwtService.generateToken(usuario);

        // 4. Devolver respuesta con token y rol del usuario
        return new LoginResponse(token, usuario.getEmail(), usuario.getRol().name());
    }

    public void eliminarUsuarioPorEmail(String email){
        Usuario usuarioEncontrado = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado"));
        usuarioRepository.delete(usuarioEncontrado);
        System.out.println("Usuario eliminado" + email);
    }

    // Método para crear un usuario administrador.
    @Transactional
    public LoginResponse registerUsuarioAdmin(RegisterRequest registerRequest){

        // Validar que el email no esté ya en uso.
        if (usuarioRepository.findByEmail(registerRequest.email()).isPresent()) {
            throw new DatosInvalidosException("El email ya está registrado.");
        }

        // 1. Crear usuario con rol ADMIN.
        Usuario usuario = Usuario.builder()
                .email(registerRequest.email())
                .password(passwordEncoder.encode(registerRequest.password()))
                .activo(true)
                .rol(Rol.ADMIN) // <-- ¡ASIGNACIÓN CORRECTA DEL ROL!
                .build();
        usuarioRepository.save(usuario);

        String token = jwtService.generateToken(usuario);
        return new LoginResponse(token, usuario.getEmail(), usuario.getRol().name());
    }

    // Método para registrar un  usuario con rol medico.
    public LoginResponse registrarMedicoAdmin(RegisterMedicoRequest medicoRequest){

        // Validar que el email no esté ya en uso.
        if (usuarioRepository.findByEmail(medicoRequest.email()).isPresent()) {
            throw new DatosInvalidosException("El email ya está registrado.");
        }
        // 1. Crear usuario con rol MEDICO.
        Usuario usuario = Usuario.builder()
                .email(medicoRequest.email())
                .password(passwordEncoder.encode(medicoRequest.password()))
                .activo(true)
                .rol(Rol.MEDICO) // <-- ¡ASIGNACIÓN CORRECTA DEL ROL!
                .build();
        usuarioRepository.save(usuario);

        // 2. Crear médico asociado al usuario
        Medico medico = Medico.builder()
                .nombre(medicoRequest.nombre())
                .especialidad(medicoRequest.especialidad())
                .telefono(medicoRequest.telefono())
                .documento(medicoRequest.documento())
                .tipoDocumento(medicoRequest.tipoDocumento())
                .usuario(usuario) // <-- ASOCIACIÓN CLAVE
                .activo(true)
                .build();

        medicoRepository.save(medico);

        String token = jwtService.generateToken(usuario);
        return new LoginResponse(token, usuario.getEmail(), usuario.getRol().name());
    }

}
