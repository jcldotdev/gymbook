package com.gymbook.repository;

import com.gymbook.entity.GrupoMuscular;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para gestionar entidades {@link GrupoMuscular}.
 *
 * <p>Hereda de {@link JpaRepository} las operaciones CRUD básicas, como guardar,
 * buscar por identificador, listar y eliminar grupos musculares.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface GrupoMuscularRepository extends JpaRepository<GrupoMuscular, Long> {
}