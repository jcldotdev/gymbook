package com.gymbook.service;

import com.gymbook.entity.Deportista;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para gestionar {@link Deportista}.
 *
 * <p>Esta interfaz actúa como contrato entre los controladores REST y la
 * implementación del servicio. Permite mantener separada la capa de controlador
 * de la capa de acceso a datos.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface DeportistaService {

    /**
     * Obtiene todos los deportistas registrados.
     *
     * @return lista completa de deportistas.
     */
    List<Deportista> findAll();

    /**
     * Busca un deportista por su identificador.
     *
     * @param id identificador del deportista.
     * @return {@link Optional} con el deportista si existe, o vacío si no se encuentra.
     */
    Optional<Deportista> findById(Long id);

    /**
     * Crea un nuevo deportista.
     *
     * @param deportista datos del deportista que se va a guardar.
     * @return deportista guardado en la base de datos.
     */
    Deportista create(Deportista deportista);

    /**
     * Actualiza los datos de un deportista existente.
     *
     * @param id identificador del deportista que se quiere actualizar.
     * @param deportista nuevos datos del deportista.
     * @return {@link Optional} con el deportista actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<Deportista> update(Long id, Deportista deportista);

    /**
     * Elimina un deportista por su identificador.
     *
     * @param id identificador del deportista que se quiere eliminar.
     * @return {@code true} si se elimina correctamente, o {@code false} si no existe.
     */
    boolean delete(Long id);
}