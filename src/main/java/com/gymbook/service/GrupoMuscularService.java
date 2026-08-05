package com.gymbook.service;

import com.gymbook.entity.GrupoMuscular;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de negocio disponibles para gestionar {@link GrupoMuscular}.
 *
 * <p>Los grupos musculares permiten clasificar los ejercicios según la zona
 * trabajada. Esta interfaz establece las operaciones CRUD necesarias para
 * mantener ese catálogo.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface GrupoMuscularService {

    /**
     * Obtiene todos los grupos musculares registrados.
     *
     * @return lista completa de grupos musculares.
     */
    List<GrupoMuscular> findAll();

    /**
     * Busca un grupo muscular por su identificador.
     *
     * @param id identificador del grupo muscular.
     * @return {@link Optional} con el grupo muscular si existe,
     *         o vacío si no se encuentra.
     */
    Optional<GrupoMuscular> findById(Long id);

    /**
     * Crea un nuevo grupo muscular.
     *
     * @param grupoMuscular datos del grupo muscular que se va a guardar.
     * @return grupo muscular guardado en la base de datos.
     */
    GrupoMuscular create(GrupoMuscular grupoMuscular);

    /**
     * Actualiza los datos de un grupo muscular existente.
     *
     * @param id identificador del grupo muscular que se quiere actualizar.
     * @param grupoMuscular nuevos datos del grupo muscular.
     * @return {@link Optional} con el grupo muscular actualizado si existe,
     *         o vacío si no se encuentra.
     */
    Optional<GrupoMuscular> update(Long id, GrupoMuscular grupoMuscular);

    /**
     * Elimina un grupo muscular por su identificador.
     *
     * @param id identificador del grupo muscular que se quiere eliminar.
     * @return {@code true} si se elimina correctamente, o {@code false} si no existe.
     */
    boolean delete(Long id);
}