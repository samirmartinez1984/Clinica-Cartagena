package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.paciente.CreatePacienteRequest;
import com.samir.ClinicacartagenaAPI1.dtos.paciente.PacienteResponse;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.PacienteMapper;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.model.Usuario;
import com.samir.ClinicacartagenaAPI1.repository.PacienteRepository;
import com.samir.ClinicacartagenaAPI1.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio relacionada con los pacientes.
 * Proporciona métodos para crear, actualizar, listar y eliminar pacientes.
 */
@Service
@RequiredArgsConstructor
public class PacienteService {

    /**
     * Inyección de dependencias necesarias para el servicio.
     */
    private final PacienteRepository pacienteRepository;
    private final PacienteMapper pacienteMapper;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Crea un nuevo paciente en el sistema después de validar que el documento y teléfono no existan.
     *
     * @param pacienteRequest El DTO con los datos para crear el nuevo paciente.
     * @return Un DTO PacienteResponse que representa al paciente recién creado.
     * @throws DatosInvalidosException si el documento o el teléfono ya están registrados.
     */
    @Transactional
    public PacienteResponse crearPaciente(CreatePacienteRequest pacienteRequest){

        if(usuarioRepository.existsByEmail(pacienteRequest.getEmail())){
            throw new DatosInvalidosException("El email ya esta registrado");
        }

        if (pacienteRepository.existsByDocumento(pacienteRequest.getDocumento())){
            throw new DatosInvalidosException("El documento ya esta asociado a otro paciente");
        }
        if (pacienteRepository.existsByTelefono(pacienteRequest.getTelefono())){
            throw new DatosInvalidosException("El teléfono ya esta asociado a un paciente");
        }
        Usuario usuario = pacienteMapper.toUsuarioEntity(pacienteRequest, passwordEncoder);
        Paciente paciente = pacienteMapper.toPacienteEntity(pacienteRequest);

        // Se establece la relación entre paciente y usuario
        paciente.setUsuario(usuario);
        usuario.setPaciente(paciente);
        Paciente pacienteCreado = pacienteRepository.save(paciente);
        return pacienteMapper.toPacienteResponse(pacienteCreado);
    }

    /**
     * Actualiza los datos de un paciente existente.
     * ADVERTENCIA: La validación actual de unicidad de teléfono/documento es simple y puede fallar
     * si se intenta actualizar un paciente sin cambiar estos campos.
     *
     * @param pacienteId El ID del paciente a actualizar.
     * @param pacienteRequest El DTO con los nuevos datos para el paciente.
     * @return Un DTO PacienteResponse que representa al paciente con sus datos actualizados.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún paciente con el ID proporcionado.
     * @throws DatosInvalidosException si el nuevo documento o teléfono ya están registrados por otro paciente.
     */
    @Transactional
    public PacienteResponse actualizarPaciente(Long pacienteId, CreatePacienteRequest pacienteRequest){

        Paciente pacienteExistente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El paciente no existe con el ID " + pacienteId));

        Usuario  usuarioExistente = pacienteExistente.getUsuario();
        if (pacienteRequest.getEmail() != null && !pacienteRequest.getEmail().equals(usuarioExistente.getEmail())) {
            usuarioRepository.findByEmailAndIdNot(pacienteRequest.getEmail(), usuarioExistente.getId())
                    .ifPresent(user -> {
                        throw new DatosInvalidosException("El nuevo email ya está en uso por otro usuario.");
                    });

            usuarioExistente.setEmail(pacienteRequest.getEmail());
            pacienteExistente.setUsuario(usuarioExistente);// Mantener sincronizados
        }

        // 3. Validar unicidad de documento (si se está cambiando)
    if (pacienteRequest.getDocumento() != null && !pacienteRequest.getDocumento().equals(pacienteExistente.getDocumento())) {
        pacienteRepository.findByDocumentoAndIdNot(pacienteRequest.getDocumento(), pacienteId)
                .ifPresent(pac -> {
                    throw new DatosInvalidosException("El nuevo documento ya está en uso por otro paciente.");
                });
        pacienteExistente.setDocumento(pacienteRequest.getDocumento());
    }

        // 4. Validar unicidad de teléfono (si se está cambiando)
        if (pacienteRequest.getTelefono() != null && !pacienteRequest.getTelefono().equals(pacienteExistente.getTelefono())) {
            pacienteRepository.findByTelefonoAndIdNot(pacienteRequest.getTelefono(), pacienteId)
                    .ifPresent(pac -> {
                        throw new DatosInvalidosException("El nuevo teléfono ya está en uso por otro paciente.");
                        });
            pacienteExistente.setTelefono(pacienteRequest.getTelefono());
        }


        pacienteExistente.setNombre(pacienteRequest.getNombre());


        pacienteExistente.setSexo(pacienteRequest.getSexo());
        pacienteExistente.setFechaNacimiento(pacienteRequest.getFechaNacimiento());

        // Persistimos la entidad en la BD.
        Paciente pacienteActualizado = pacienteRepository.save(pacienteExistente);

        // Convertimos la entidad en DTO pacienteResponse usando el mapper.
        return pacienteMapper.toPacienteResponse(pacienteActualizado);
    }

    /**
     * Obtiene una lista de todos los pacientes registrados en el sistema.
     *
     * @return Una lista de DTO PacienteResponse.
     * @throws RecursoNoEncontradoExcepcion si no hay pacientes registrados en la base de datos.
     */
    @Transactional(readOnly = true)
    public List<PacienteResponse> listarPacientes(){
        List<Paciente> pacientes = pacienteRepository.findAll();
        if (pacientes.isEmpty()){
            throw new RecursoNoEncontradoExcepcion("La lista de pacientes no puede estar vacía");
        }
        return pacientes.stream().map(pacienteMapper::toPacienteResponse)
                .collect(Collectors.toList());
    }

    /**
     * Elimina un paciente del sistema por su ID.
     *
     * @param pacienteId El ID del paciente a eliminar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún paciente con el ID proporcionado.
     */
    @Transactional
    public void eliminarPaciente(Long pacienteId){
        Paciente pacienteExistente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El paciente no existe con el ID " + pacienteId));
        pacienteRepository.delete(pacienteExistente);
    }

    /**
     * Busca y obtiene un paciente por su ID.
     *
     * @param pacienteId El ID del paciente a buscar.
     * @return Un DTO PacienteResponse con los datos del paciente encontrado.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún paciente con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public PacienteResponse buscarPacientePorId(Long pacienteId){
        Paciente pacienteBuscado = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El paciente no existe con el ID " + pacienteId));
        return pacienteMapper.toPacienteResponse(pacienteBuscado);
    }
}
