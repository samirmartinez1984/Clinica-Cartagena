package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.inventario.CreateInventarioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.inventario.InventarioResponse;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.InventarioMapper;
import com.samir.ClinicacartagenaAPI1.model.Inventario;
import com.samir.ClinicacartagenaAPI1.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio del inventario de medicamentos.
 * Proporciona métodos para el CRUD de items de inventario y para la gestión de stock.
 */
@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioRepository inventarioRepository;
    private final InventarioMapper inventarioMapper;

    /**
     * Crea un nuevo item en el inventario.
     *
     * @param inventarioRequest DTO con los datos del nuevo item.
     * @return DTO de respuesta del item creado.
     */
    @Transactional
    public InventarioResponse crearInventario(CreateInventarioRequest inventarioRequest){
        Inventario inventario = inventarioMapper.toEntity(inventarioRequest);
        Inventario inventarioGuardado = inventarioRepository.save(inventario);
        return inventarioMapper.toInventarioResponse(inventarioGuardado);
    }

    /**
     * Busca y obtiene un item del inventario por su ID.
     *
     * @param inventarioId ID del item a buscar.
     * @return DTO de respuesta del item encontrado.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra el item.
     */
    @Transactional(readOnly = true)
    public InventarioResponse buscarInventarioPorId(Long inventarioId){
        Inventario inventarioBuscado = inventarioRepository.findById(inventarioId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El inventario (medicamento) no existe con el ID " + inventarioId));
        return inventarioMapper.toInventarioResponse(inventarioBuscado);
    }

    /**
     * Obtiene una lista de todos los items registrados en el inventario.
     *
     * @return Una lista de DTOs de respuesta de inventario.
     * @throws RecursoNoEncontradoExcepcion si el inventario está vacío.
     */
    @Transactional(readOnly = true)
    public List<InventarioResponse> listarLosInventarios(){
        List<Inventario> inventarios = inventarioRepository.findAll();
        if (inventarios.isEmpty()){
            throw new RecursoNoEncontradoExcepcion
                    ("La lista de los inventarios no puede estar vacía");
        }
        return inventarios.stream().map(inventarioMapper::toInventarioResponse)
                .collect(Collectors.toList());
    }

    /**
     * Actualiza un item existente en el inventario.
     *
     * @param inventarioRequest DTO con los nuevos datos.
     * @param inventarioId ID del item a actualizar.
     * @return DTO de respuesta del item actualizado.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra el item.
     */
    @Transactional
    public InventarioResponse actualizarInventario( Long inventarioId, CreateInventarioRequest inventarioRequest){
        Inventario inventarioExistente = inventarioRepository.findById(inventarioId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El inventario (medicamento) no existe con el ID " + inventarioId));

        inventarioExistente.setNombreMedicamento(inventarioRequest.getNombreMedicamento());
        inventarioExistente.setPresentacion(inventarioRequest.getPresentacion());
        inventarioExistente.setCantidadDisponible(inventarioRequest.getCantidadDisponible());

        Inventario inventarioActualizado = inventarioRepository.save(inventarioExistente);
        return inventarioMapper.toInventarioResponse(inventarioActualizado);
    }

    /**
     * Elimina un item del inventario por su ID.
     * No permite la eliminación si el medicamento está asociado a alguna receta existente.
     *
     * @param inventarioId ID del item a eliminar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra el item.
     * @throws DatosInvalidosException si el item está asociado a una o más recetas.
     */
    @Transactional
    public void eliminarInventario(Long inventarioId){
        Inventario inventarioExistente = inventarioRepository.findById(inventarioId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El inventario no existe con el ID " + inventarioId));

        if (!inventarioExistente.getDetalleRecetas().isEmpty()){
            throw new DatosInvalidosException("No se puede eliminar el inventario, ya que está asociado a una o más recetas.");
        }
        inventarioRepository.deleteById(inventarioId);
    }

    /**
     * Descuenta una cantidad específica del stock de un item de inventario.
     * Método de ayuda para ser usado por otros servicios (ej. RecetaService).
     *
     * @param inventarioId ID del item a descontar.
     * @param cantidad Cantidad a descontar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra el item.
     * @throws DatosInvalidosException si el stock es insuficiente.
     */
    @Transactional
    public void descontarStock(Long inventarioId, Integer cantidad){
        Inventario inventarioExistente = inventarioRepository.findById(inventarioId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El inventario no existe con el ID " + inventarioId));

        if (inventarioExistente.getCantidadDisponible() < cantidad){
            throw new DatosInvalidosException
                    ("Stock insuficiente para el medicamento "
                            + inventarioExistente.getNombreMedicamento());
        }
        inventarioExistente.setCantidadDisponible(inventarioExistente.getCantidadDisponible() - cantidad);
        inventarioRepository.save(inventarioExistente);
    }

    /**
     * Repone una cantidad específica al stock de un item de inventario.
     * Método de ayuda para ser usado por otros servicios (ej. al cancelar una receta).
     *
     * @param inventarioId ID del item a reponer.
     * @param cantidad Cantidad a reponer.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra el item.
     */
    @Transactional
    public void reponerStock(Long inventarioId, Integer cantidad){
        Inventario inventarioExistente = inventarioRepository.findById(inventarioId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El inventario no existe con el ID " + inventarioId));

        inventarioExistente.setCantidadDisponible(inventarioExistente.getCantidadDisponible() + cantidad);
        inventarioRepository.save(inventarioExistente);
    }
}
