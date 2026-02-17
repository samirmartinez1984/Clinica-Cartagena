package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.medico.CreateMedicoRequest;
import com.samir.ClinicacartagenaAPI1.dtos.medico.MedicoResponse;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.MedicoMapper;
import com.samir.ClinicacartagenaAPI1.model.Medico;
import com.samir.ClinicacartagenaAPI1.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio relacionada con los médicos.
 * Proporciona métodos para crear, actualizar, listar y eliminar médicos.
 */
@Service
@RequiredArgsConstructor
public class MedicoService {

    /**
     * Inyección de dependencias necesarias para medicoService.
     */
    private final MedicoRepository medicoRepository;
    private final MedicoMapper medicoMapper;

    /**
     * Crea un nuevo médico en el sistema después de validar que el email y teléfono no existan.
     *
     * @param medicoRequest El DTO con los datos para crear el nuevo médico.
     * @return Un DTO MedicoResponse que representa al médico recién creado.
     * @throws DatosInvalidosException si el email o el teléfono ya están registrados.
     */
    @Transactional
    public MedicoResponse crearMedico(CreateMedicoRequest medicoRequest) {

        if (medicoRepository.existsByEmail(medicoRequest.getEmail())) {
            throw new DatosInvalidosException("El email ya esta asociado a un medico");
        }
        if (medicoRepository.existsByTelefono(medicoRequest.getTelefono())) {
            throw new DatosInvalidosException("El teléfono ya esta asociado aun medico");
        }
        Medico medico = medicoMapper.toEntity(medicoRequest);
        Medico medicoCreado = medicoRepository.save(medico);
        return medicoMapper.toMedicoResponse(medicoCreado);
    }

    /**
     * Actualiza los datos de un médico existente.
     * ADVERTENCIA: La validación actual de unicidad de teléfono/email es simple y puede fallar
     * si se intenta actualizar un médico sin cambiar estos campos.
     *
     * @param medicoId El ID del médico a actualizar.
     * @param medicoRequest El DTO con los nuevos datos para el médico.
     * @return Un DTO MedicoResponse que representa al médico con sus datos actualizados.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún médico con el ID proporcionado.
     * @throws DatosInvalidosException si el nuevo email o teléfono ya están registrados por otro médico.
     */
    @Transactional
    public MedicoResponse actualizarMedico( Long medicoId, CreateMedicoRequest medicoRequest) {

        Medico medicoExistente = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("el medico no existe con el ID " + medicoId));

        if (medicoRepository.existsByEmail(medicoRequest.getEmail())) {
            throw new DatosInvalidosException("El email ya esta asociado a un medico");
        }
        if (medicoRepository.existsByTelefono(medicoRequest.getTelefono())) {
            throw new DatosInvalidosException("El teléfono ya esta asociado aun medico");
        }

        // Actualizar los campos del DTO request.
        medicoExistente.setNombre(medicoRequest.getNombre());
        medicoExistente.setEspecialidad(medicoRequest.getEspecialidad());
        medicoExistente.setEmail(medicoRequest.getEmail());
        medicoExistente.setTelefono(medicoRequest.getTelefono());
        medicoExistente.setActivo(true);
        medicoExistente.setTipoDocumento(medicoRequest.getTipoDocumento());

        // Persistir el médico actualizado en BD.
        Medico medicoActualizado = medicoRepository.save(medicoExistente);

        // Construir la DTO response, convirtiendo la entidad a DTO response con el mapper.
        return medicoMapper.toMedicoResponse(medicoActualizado);
    }

    /**
     * Obtiene una lista de todos los médicos registrados en el sistema.
     *
     * @return Una lista de DTO MedicoResponse.
     * @throws RecursoNoEncontradoExcepcion si no hay médicos registrados en la base de datos.
     */
    @Transactional(readOnly = true)
    public List<MedicoResponse> listarMedicos(){
        List<Medico> medicos = medicoRepository.findAll();
        if (medicos.isEmpty()){
            throw new RecursoNoEncontradoExcepcion("La lista de medicos no puede estar vacía");
        }
        return medicos.stream().map(medicoMapper::toMedicoResponse)
                .collect(Collectors.toList());
    }

    /**
     * Elimina un médico del sistema por su ID.
     *
     * @param medicoId El ID del médico a eliminar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún médico con el ID proporcionado.
     */
    @Transactional
    public void eliminarMedico(Long medicoId){
        Medico medicoExistente = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El medico no existe con el ID " + medicoId));
        medicoRepository.deleteById(medicoId);
    }

    /**
     * Busca y obtiene un médico por su ID.
     *
     * @param medicoId El ID del médico a buscar.
     * @return Un DTO MedicoResponse con los datos del médico encontrado.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ningún médico con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public MedicoResponse buscarMedicoPorId(Long medicoId){
        Medico medicoBuscado = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El medico no existe con el ID " + medicoId));
        return medicoMapper.toMedicoResponse(medicoBuscado);
    }
}
