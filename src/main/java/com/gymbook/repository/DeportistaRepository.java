package com.gymbook.repository;

import com.gymbook.entity.Deportista;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para gestionar entidades {@link Deportista}.
 *
 * <p>Hereda de {@link JpaRepository} las operaciones CRUD básicas, como guardar,
 * buscar por identificador, listar y eliminar deportistas.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface DeportistaRepository extends JpaRepository<Deportista, Long> {
}