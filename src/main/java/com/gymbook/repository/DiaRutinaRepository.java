package com.gymbook.repository;

import com.gymbook.entity.DiaRutina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio JPA para gestionar entidades {@link DiaRutina}.
 *
 * <p>Hereda las operaciones CRUD básicas de {@link JpaRepository} y añade
 * una consulta para obtener los días de una rutina ordenados por su posición.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
public interface DiaRutinaRepository extends JpaRepository<DiaRutina, Long> {

    /**
     * Busca los días asociados a una rutina y los ordena por el campo {@code ordenDia}.
     *
     * @param rutinaId identificador de la rutina.
     * @return lista de días de rutina ordenados.
     */
    List<DiaRutina> findByRutinaIdOrderByOrdenDiaAsc(Long rutinaId);
}