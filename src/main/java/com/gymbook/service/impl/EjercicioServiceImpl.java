package com.gymbook.service.impl;

import com.gymbook.entity.Ejercicio;
import com.gymbook.entity.GrupoMuscular;
import com.gymbook.repository.EjercicioRepository;
import com.gymbook.repository.GrupoMuscularRepository;
import com.gymbook.service.EjercicioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link EjercicioService}.
 *
 * <p>Gestiona el catálogo de ejercicios de GymBook. Además de las operaciones
 * CRUD, permite actualizar la relación muchos a muchos entre ejercicios y
 * grupos musculares.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Service
public class EjercicioServiceImpl implements EjercicioService {

    private final EjercicioRepository ejercicioRepository;
    private final GrupoMuscularRepository grupoMuscularRepository;

    /**
     * Crea el servicio con los repositorios necesarios.
     *
     * @param ejercicioRepository repositorio de ejercicios.
     * @param grupoMuscularRepository repositorio de grupos musculares.
     */
    public EjercicioServiceImpl(EjercicioRepository ejercicioRepository,
                                GrupoMuscularRepository grupoMuscularRepository) {
        this.ejercicioRepository = ejercicioRepository;
        this.grupoMuscularRepository = grupoMuscularRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Ejercicio> findAll() {
        return ejercicioRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Ejercicio> findById(Long id) {
        return ejercicioRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Ejercicio create(Ejercicio ejercicio) {
        return ejercicioRepository.save(ejercicio);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Ejercicio> update(Long id, Ejercicio ejercicio) {
        Optional<Ejercicio> ejercicioActualizado = Optional.empty();
        Optional<Ejercicio> ejercicioExistente = ejercicioRepository.findById(id);

        if (ejercicioExistente.isPresent()) {
            Ejercicio ejercicioGuardado = ejercicioExistente.get();

            ejercicioGuardado.setNombre(ejercicio.getNombre());
            ejercicioGuardado.setDescripcion(ejercicio.getDescripcion());
            ejercicioGuardado.setTipo(ejercicio.getTipo());
            ejercicioGuardado.setDificultad(ejercicio.getDificultad());

            ejercicioActualizado = Optional.of(ejercicioRepository.save(ejercicioGuardado));
        }

        return ejercicioActualizado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(Long id) {
        boolean eliminado = false;
        Optional<Ejercicio> ejercicioExistente = ejercicioRepository.findById(id);

        if (ejercicioExistente.isPresent()) {
            ejercicioRepository.delete(ejercicioExistente.get());
            eliminado = true;
        }

        return eliminado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Ejercicio> asignarGruposMusculares(Long id, List<Long> grupoMuscularIds) {
        Optional<Ejercicio> ejercicioActualizado = Optional.empty();
        Optional<Ejercicio> ejercicioExistente = ejercicioRepository.findById(id);

        if (ejercicioExistente.isPresent()) {
            Ejercicio ejercicio = ejercicioExistente.get();
            List<GrupoMuscular> gruposMusculares = grupoMuscularRepository.findAllById(grupoMuscularIds);

            ejercicio.setGruposMusculares(gruposMusculares);

            ejercicioActualizado = Optional.of(ejercicioRepository.save(ejercicio));
        }

        return ejercicioActualizado;
    }
}