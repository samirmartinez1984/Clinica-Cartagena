package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.servicio.CreateServicioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.servicio.ServicioResponse;
import com.samir.ClinicacartagenaAPI1.enums.CategoriaServicio;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.ServicioMapper;
import com.samir.ClinicacartagenaAPI1.model.Servicio;
import com.samir.ClinicacartagenaAPI1.repository.ServicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio encargado de la lógica de negocio relacionada con los Servicios Médicos.
 * Gestiona la creación, actualización, listado y desactivación de los servicios ofrecidos por la clínica.
 */
@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final ServicioMapper servicioMapper;

    /**
     * Crea un nuevo servicio médico en el sistema.
     * Válida que no exista otro servicio con el mismo nombre antes de crearlo.
     *
     * @param servicioRequest DTO con la información del nuevo servicio.
     * @return DTO con la información del servicio creado.
     * @throws DatosInvalidosException Si ya existe un servicio con el mismo nombre.
     */
    @Transactional
    public ServicioResponse crearServicio(CreateServicioRequest servicioRequest) {

        // 1. Validar unicidad del nombre
        if (servicioRepository.existsByNombreServicio(servicioRequest.getNombreServicio())) {
            throw new DatosInvalidosException("Ya existe un servicio con el nombre '" + servicioRequest.getNombreServicio() + "' en la base de datos.");
        }

        // 2. Transformar DTO a entidad
        Servicio servicio = servicioMapper.toEntity(servicioRequest);

        // 3. Persistir el servicio creado
        Servicio servicioCreado = servicioRepository.save(servicio);

        // 4. Retornar respuesta
        return servicioMapper.toServicioResponse(servicioCreado);
    }

    /**
     * Obtiene la lista de todos los servicios médicos registrados.
     *
     * @return Lista de DTOs de servicios.
     * @throws RecursoNoEncontradoExcepcion Si no hay servicios registrados en el sistema.
     */
    @Transactional(readOnly = true)
    public List<ServicioResponse> listarServicios() {
        List<Servicio> servicios = servicioRepository.findAll();
        if (servicios.isEmpty()) {
            throw new RecursoNoEncontradoExcepcion("No se encontraron servicios médicos registrados en el sistema.");
        }
        return servicios.stream()
                .map(servicioMapper::toServicioResponse)
                .collect(Collectors.toList());
    }

    /**
     * Busca un servicio médico por su ID único.
     *
     * @param servicioId El ID del servicio a buscar.
     * @return DTO con la información del servicio encontrado.
     * @throws RecursoNoEncontradoExcepcion Si no existe un servicio con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public ServicioResponse buscarServicioPorId(Long servicioId){
        Servicio servicioBuscado = servicioRepository.findById(servicioId)
                .orElseThrow(()-> new RecursoNoEncontradoExcepcion
                        ("El servicio no se encuentra con el ID " + servicioId));
        return servicioMapper.toServicioResponse(servicioBuscado);
    }

    /**
     * Desactiva un servicio médico (borrado lógico).
     * Si el servicio ya está inactivo, no realiza cambios y retorna el estado actual.
     *
     * @param id El ID del servicio a desactivar.
     * @return DTO con la información del servicio actualizado.
     * @throws RecursoNoEncontradoExcepcion Si no existe un servicio con el ID proporcionado.
     */
    @Transactional
    public ServicioResponse desactivarServicio(Long id){
        // 1. Buscar servicio existente
        Servicio servicioExistente = servicioRepository.findById(id)
                .orElseThrow(()-> new RecursoNoEncontradoExcepcion(
                        "El servicio no se encuentra con el ID " + id));

        // 2. Validar si ya está inactivo para evitar escrituras innecesarias
        if (!servicioExistente.getActivo()){
            return servicioMapper.toServicioResponse(servicioExistente);
        }

        // 3. Cambiar estado a inactivo
        servicioExistente.setActivo(false);

        // 4. Persistir cambios
        Servicio servicioActualizado = servicioRepository.save(servicioExistente);
        return servicioMapper.toServicioResponse(servicioActualizado);
    }

    /**
     * Actualiza la información de un servicio médico existente.
     * Válida que el precio no sea negativo y que el nuevo nombre no esté duplicado en otro servicio.
     *
     * @param id El ID del servicio a actualizar.
     * @param servicioRequest DTO con los nuevos datos del servicio.
     * @return DTO con la información del servicio actualizado.
     * @throws RecursoNoEncontradoExcepcion Si no existe un servicio con el ID proporcionado.
     * @throws DatosInvalidosException Si el precio es negativo o el nombre ya está en uso por otro servicio.
     */
    @Transactional
    public ServicioResponse actualizarServicio(Long id, CreateServicioRequest servicioRequest){
        // 1. Buscar servicio existente
        Servicio servicioExistente = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El servicio no existe con el ID " + id));

        // 2. Validar precio
        if(servicioRequest.getPrecio() < 0){
            throw new DatosInvalidosException("El precio del servicio no puede ser menor que cero.");
        }

        // 3. Validar unicidad del nombre (solo si el nombre ha cambiado)
        if (!servicioExistente.getNombreServicio().equals(servicioRequest.getNombreServicio())
                && servicioRepository.existsByNombreServicio(servicioRequest.getNombreServicio())){
            throw new DatosInvalidosException("Ya existe otro servicio con el nombre '" + servicioRequest.getNombreServicio() + "'.");
        }

        // 4. Actualizar campos
        servicioExistente.setNombreServicio(servicioRequest.getNombreServicio());
        servicioExistente.setDescripcion(servicioRequest.getDescripcion());
        servicioExistente.setPrecio(servicioRequest.getPrecio());
        
        // Corrección: Convertir String a Enum
        servicioExistente.setCategoria(CategoriaServicio.valueOf(String.valueOf(servicioRequest.getCategoria())));

        // 5. Guardar y retornar
        Servicio servicioActualizado = servicioRepository.save(servicioExistente);
        return servicioMapper.toServicioResponse(servicioActualizado);
    }
}
