package com.gymbook.service.impl;

import com.gymbook.entity.GrupoMuscular;
import com.gymbook.repository.GrupoMuscularRepository;
import com.gymbook.service.GrupoMuscularService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link GrupoMuscularService}.
 *
 * <p>Gestiona el catálogo de grupos musculares usado para clasificar
 * los ejercicios de la aplicación.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Service
public class GrupoMuscularServiceImpl implements GrupoMuscularService {

    private final GrupoMuscularRepository grupoMuscularRepository;

    /**
     * Crea el servicio con el repositorio de grupos musculares.
     *
     * @param grupoMuscularRepository repositorio de grupos musculares.
     */
    public GrupoMuscularServiceImpl(GrupoMuscularRepository grupoMuscularRepository) {
        this.grupoMuscularRepository = grupoMuscularRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<GrupoMuscular> findAll() {
        return grupoMuscularRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<GrupoMuscular> findById(Long id) {
        return grupoMuscularRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GrupoMuscular create(GrupoMuscular grupoMuscular) {
        return grupoMuscularRepository.save(grupoMuscular);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<GrupoMuscular> update(Long id, GrupoMuscular grupoMuscular) {
        Optional<GrupoMuscular> grupoActualizado = Optional.empty();
        Optional<GrupoMuscular> grupoExistente = grupoMuscularRepository.findById(id);

        if (grupoExistente.isPresent()) {
            GrupoMuscular grupoGuardado = grupoExistente.get();

            grupoGuardado.setNombre(grupoMuscular.getNombre());
            grupoGuardado.setDescripcion(grupoMuscular.getDescripcion());

            grupoActualizado = Optional.of(grupoMuscularRepository.save(grupoGuardado));
        }

        return grupoActualizado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(Long id) {
        boolean eliminado = false;
        Optional<GrupoMuscular> grupoExistente = grupoMuscularRepository.findById(id);

        if (grupoExistente.isPresent()) {
            grupoMuscularRepository.delete(grupoExistente.get());
            eliminado = true;
        }

        return eliminado;
    }
}