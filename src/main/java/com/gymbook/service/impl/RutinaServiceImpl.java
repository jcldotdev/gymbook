package com.gymbook.service.impl;

import com.gymbook.entity.Rutina;
import com.gymbook.repository.RutinaRepository;
import com.gymbook.service.RutinaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link RutinaService}.
 *
 * <p>Gestiona las operaciones principales sobre rutinas. La lógica de días
 * concretos de entrenamiento se gestiona desde {@code DiaRutinaServiceImpl},
 * manteniendo separadas las responsabilidades de cada entidad.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Service
public class RutinaServiceImpl implements RutinaService {

    private final RutinaRepository rutinaRepository;

    /**
     * Crea el servicio con el repositorio de rutinas.
     *
     * @param rutinaRepository repositorio de rutinas.
     */
    public RutinaServiceImpl(RutinaRepository rutinaRepository) {
        this.rutinaRepository = rutinaRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Rutina> findAll() {
        return rutinaRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Rutina> findById(Long id) {
        return rutinaRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Rutina create(Rutina rutina) {
        return rutinaRepository.save(rutina);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Rutina> update(Long id, Rutina rutina) {
        Optional<Rutina> rutinaActualizada = Optional.empty();
        Optional<Rutina> rutinaExistente = rutinaRepository.findById(id);

        if (rutinaExistente.isPresent()) {
            Rutina rutinaGuardada = rutinaExistente.get();

            rutinaGuardada.setNombre(rutina.getNombre());
            rutinaGuardada.setObjetivo(rutina.getObjetivo());
            rutinaGuardada.setDeportista(rutina.getDeportista());

            rutinaActualizada = Optional.of(rutinaRepository.save(rutinaGuardada));
        }

        return rutinaActualizada;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(Long id) {
        boolean eliminado = false;
        Optional<Rutina> rutinaExistente = rutinaRepository.findById(id);

        if (rutinaExistente.isPresent()) {
            rutinaRepository.delete(rutinaExistente.get());
            eliminado = true;
        }

        return eliminado;
    }
}