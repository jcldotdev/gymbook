package com.gymbook.service;

import com.gymbook.entity.Rutina;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para gestionar {@link Rutina}.
 *
 * <p>Las rutinas son uno de los recursos principales de GymBook. Esta interfaz
 * establece las operaciones CRUD necesarias para consultarlas, crearlas,
 * modificarlas y eliminarlas.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface RutinaService {

    /**
     * Obtiene todas las rutinas registradas.
     *
     * @return lista completa de rutinas.
     */
    List<Rutina> findAll();

    /**
     * Busca una rutina por su identificador.
     *
     * @param id identificador de la rutina.
     * @return {@link Optional} con la rutina si existe, o vacío si no se encuentra.
     */
    Optional<Rutina> findById(Long id);

    /**
     * Crea una nueva rutina.
     *
     * @param rutina datos de la rutina que se va a guardar.
     * @return rutina guardada en la base de datos.
     */
    Rutina create(Rutina rutina);

    /**
     * Actualiza los datos principales de una rutina existente.
     *
     * @param id identificador de la rutina que se quiere actualizar.
     * @param rutina nuevos datos de la rutina.
     * @return {@link Optional} con la rutina actualizada si existe,
     *         o vacío si no se encuentra.
     */
    Optional<Rutina> update(Long id, Rutina rutina);

    /**
     * Elimina una rutina por su identificador.
     *
     * @param id identificador de la rutina que se quiere eliminar.
     * @return {@code true} si se elimina correctamente, o {@code false} si no existe.
     */
    boolean delete(Long id);
}