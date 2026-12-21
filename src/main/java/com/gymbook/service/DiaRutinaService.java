package com.gymbook.service;

import com.gymbook.entity.DiaRutina;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para gestionar {@link DiaRutina}.
 *
 * <p>Un día de rutina pertenece a una {@code Rutina} y contiene los ejercicios
 * que se deben realizar en una sesión concreta. Esta interfaz también incluye
 * la operación necesaria para gestionar la relación muchos a muchos con
 * los ejercicios.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface DiaRutinaService {

    /**
     * Obtiene todos los días de rutina registrados.
     *
     * @return lista completa de días de rutina.
     */
    List<DiaRutina> findAll();

    /** Devuelve los días de la rutina ordenados por su posición. */
    List<DiaRutina> findByRutinaId(Long rutinaId);

    /**
     * Busca un día de rutina por su identificador.
     *
     * @param id identificador del día de rutina.
     * @return {@link Optional} con el día de rutina si existe,
     *         o vacío si no se encuentra.
     */
    Optional<DiaRutina> findById(Long id);

    /**
     * Crea un nuevo día de rutina.
     *
     * @param diaRutina datos del día de rutina que se va a guardar.
     * @return día de rutina guardado en la base de datos.
     */
    DiaRutina create(DiaRutina diaRutina);

    /**
     * Actualiza los datos principales de un día de rutina existente.
     *
     * @param id identificador del día de rutina que se quiere actualizar.
     * @param diaRutina nuevos datos del día de rutina.
     * @return {@link Optional} con el día actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<DiaRutina> update(Long id, DiaRutina diaRutina);

    /**
     * Elimina un día de rutina por su identificador.
     *
     * @param id identificador del día de rutina que se quiere eliminar.
     * @return {@code true} si se elimina correctamente, o {@code false} si no existe.
     */
    boolean delete(Long id);

    /**
     * Asigna una lista de ejercicios a un día de rutina.
     *
     * <p>Esta operación actualiza la relación muchos a muchos entre
     * {@link DiaRutina} y {@code Ejercicio} a partir de los identificadores
     * recibidos desde el frontend.</p>
     *
     * @param id identificador del día de rutina.
     * @param ejercicioIds identificadores de los ejercicios seleccionados.
     * @return {@link Optional} con el día actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<DiaRutina> asignarEjercicios(Long id, List<Long> ejercicioIds);
}
