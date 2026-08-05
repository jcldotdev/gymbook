package com.gymbook.service.impl;

import com.gymbook.entity.Deportista;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DeportistaRepository;
import com.gymbook.repository.RutinaRepository;
import com.gymbook.service.DeportistaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link DeportistaService}.
 *
 * <p>Gestiona las operaciones de negocio relacionadas con los deportistas
 * y coordina el acceso a los repositorios necesarios. En el borrado de un
 * deportista, las rutinas asociadas se conservan como rutinas generales
 * de GymBook.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Service
public class DeportistaServiceImpl implements DeportistaService {

    private final DeportistaRepository deportistaRepository;
    private final RutinaRepository rutinaRepository;

    /**
     * Crea el servicio con los repositorios necesarios.
     *
     * @param deportistaRepository repositorio de deportistas.
     * @param rutinaRepository repositorio de rutinas.
     */
    public DeportistaServiceImpl(DeportistaRepository deportistaRepository,
                                 RutinaRepository rutinaRepository) {
        this.deportistaRepository = deportistaRepository;
        this.rutinaRepository = rutinaRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Deportista> findAll() {
        return deportistaRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Deportista> findById(Long id) {
        return deportistaRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Deportista create(Deportista deportista) {
        return deportistaRepository.save(deportista);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Deportista> update(Long id, Deportista deportista) {
        Optional<Deportista> deportistaActualizado = Optional.empty();
        Optional<Deportista> deportistaExistente = deportistaRepository.findById(id);

        if (deportistaExistente.isPresent()) {
            Deportista deportistaGuardado = deportistaExistente.get();

            deportistaGuardado.setNombre(deportista.getNombre());
            deportistaGuardado.setEmail(deportista.getEmail());
            deportistaGuardado.setNivel(deportista.getNivel());

            deportistaActualizado = Optional.of(deportistaRepository.save(deportistaGuardado));
        }

        return deportistaActualizado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(Long id) {
        boolean eliminado = false;
        Optional<Deportista> deportistaExistente = deportistaRepository.findById(id);

        if (deportistaExistente.isPresent()) {
            List<Rutina> rutinasDelDeportista = rutinaRepository.findByDeportistaId(id);

            rutinasDelDeportista.forEach(rutina -> rutina.setDeportista(null));
            rutinaRepository.saveAll(rutinasDelDeportista);

            deportistaRepository.delete(deportistaExistente.get());
            eliminado = true;
        }

        return eliminado;
    }
}