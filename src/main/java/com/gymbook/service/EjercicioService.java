package com.gymbook.service;

import com.gymbook.entity.Ejercicio;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para gestionar {@link Ejercicio}.
 *
 * <p>Los ejercicios forman el catálogo principal que después se asigna a los
 * días de rutina. Esta interfaz también incluye la operación necesaria para
 * gestionar la relación muchos a muchos con los grupos musculares.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface EjercicioService {

    /**
     * Obtiene todos los ejercicios registrados.
     *
     * @return lista completa de ejercicios.
     */
    List<Ejercicio> findAll();

    /**
     * Busca un ejercicio por su identificador.
     *
     * @param id identificador del ejercicio.
     * @return {@link Optional} con el ejercicio si existe, o vacío si no se encuentra.
     */
    Optional<Ejercicio> findById(Long id);

    /**
     * Crea un nuevo ejercicio.
     *
     * @param ejercicio datos del ejercicio que se va a guardar.
     * @return ejercicio guardado en la base de datos.
     */
    Ejercicio create(Ejercicio ejercicio);

    /**
     * Actualiza los datos principales de un ejercicio existente.
     *
     * @param id identificador del ejercicio que se quiere actualizar.
     * @param ejercicio nuevos datos del ejercicio.
     * @return {@link Optional} con el ejercicio actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<Ejercicio> update(Long id, Ejercicio ejercicio);

    /**
     * Elimina un ejercicio por su identificador.
     *
     * @param id identificador del ejercicio que se quiere eliminar.
     * @return {@code true} si se elimina correctamente, o {@code false} si no existe.
     */
    boolean delete(Long id);

    /**
     * Asigna una lista de grupos musculares a un ejercicio.
     *
     * <p>Esta operación actualiza la relación muchos a muchos entre
     * {@link Ejercicio} y {@code GrupoMuscular} a partir de los identificadores
     * recibidos desde el frontend.</p>
     *
     * @param id identificador del ejercicio.
     * @param grupoMuscularIds identificadores de los grupos musculares seleccionados.
     * @return {@link Optional} con el ejercicio actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<Ejercicio> asignarGruposMusculares(Long id, List<Long> grupoMuscularIds);
}