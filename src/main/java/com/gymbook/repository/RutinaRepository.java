package com.gymbook.repository;

import com.gymbook.entity.Rutina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio JPA para gestionar entidades {@link Rutina}.
 *
 * <p>Hereda las operaciones CRUD básicas de {@link JpaRepository} y añade
 * consultas específicas para obtener rutinas asociadas a un deportista.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface RutinaRepository extends JpaRepository<Rutina, Long> {

    /**
     * Busca las rutinas asociadas a un deportista concreto.
     *
     * @param deportistaId identificador del deportista.
     * @return lista de rutinas aportadas por el deportista.
     */
    List<Rutina> findByDeportistaId(Long deportistaId);
}