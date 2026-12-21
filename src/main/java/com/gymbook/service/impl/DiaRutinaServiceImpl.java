package com.gymbook.service.impl;

import com.gymbook.entity.DiaRutina;
import com.gymbook.entity.Ejercicio;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DiaRutinaRepository;
import com.gymbook.repository.EjercicioRepository;
import com.gymbook.repository.RutinaRepository;
import com.gymbook.service.DiaRutinaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link DiaRutinaService}.
 *
 * <p>Gestiona los días que forman una rutina. Además de las operaciones CRUD,
 * se encarga de mantener actualizado el número de días semanales de la rutina
 * y de gestionar la relación muchos a muchos entre días de rutina y ejercicios.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Service
public class DiaRutinaServiceImpl implements DiaRutinaService {

    private final DiaRutinaRepository diaRutinaRepository;
    private final EjercicioRepository ejercicioRepository;
    private final RutinaRepository rutinaRepository;

    /**
     * Crea el servicio con los repositorios necesarios.
     *
     * @param diaRutinaRepository repositorio de días de rutina.
     * @param ejercicioRepository repositorio de ejercicios.
     * @param rutinaRepository repositorio de rutinas.
     */
    public DiaRutinaServiceImpl(DiaRutinaRepository diaRutinaRepository,
                                EjercicioRepository ejercicioRepository,
                                RutinaRepository rutinaRepository) {
        this.diaRutinaRepository = diaRutinaRepository;
        this.ejercicioRepository = ejercicioRepository;
        this.rutinaRepository = rutinaRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<DiaRutina> findAll() {
        return diaRutinaRepository.findAll();
    }

    @Override
    public List<DiaRutina> findByRutinaId(Long rutinaId) {
        return diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(rutinaId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<DiaRutina> findById(Long id) {
        return diaRutinaRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DiaRutina create(DiaRutina diaRutina) {
        DiaRutina diaRutinaCreado = diaRutinaRepository.save(diaRutina);
        Long rutinaId = obtenerRutinaId(diaRutinaCreado);

        reordenarDiasRutina(rutinaId);
        actualizarDiasSemana(rutinaId);

        return diaRutinaRepository.findById(diaRutinaCreado.getId()).orElse(diaRutinaCreado);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<DiaRutina> update(Long id, DiaRutina diaRutina) {
        Optional<DiaRutina> diaActualizado = Optional.empty();
        Optional<DiaRutina> diaExistente = diaRutinaRepository.findById(id);

        if (diaExistente.isPresent()) {
            DiaRutina diaGuardado = diaExistente.get();
            Long rutinaId = obtenerRutinaId(diaGuardado);

            diaGuardado.setNombre(diaRutina.getNombre());
            diaGuardado.setDescripcion(diaRutina.getDescripcion());

            diaGuardado = diaRutinaRepository.save(diaGuardado);
            actualizarDiasSemana(rutinaId);

            diaActualizado = Optional.of(diaGuardado);
        }

        return diaActualizado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(Long id) {
        boolean eliminado = false;
        Optional<DiaRutina> diaExistente = diaRutinaRepository.findById(id);

        if (diaExistente.isPresent()) {
            DiaRutina diaGuardado = diaExistente.get();
            Long rutinaId = obtenerRutinaId(diaGuardado);

            diaGuardado.getEjercicios().clear();
            diaRutinaRepository.save(diaGuardado);
            diaRutinaRepository.delete(diaGuardado);

            reordenarDiasRutina(rutinaId);
            actualizarDiasSemana(rutinaId);

            eliminado = true;
        }

        return eliminado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<DiaRutina> asignarEjercicios(Long id, List<Long> ejercicioIds) {
        Optional<DiaRutina> diaActualizado = Optional.empty();
        Optional<DiaRutina> diaExistente = diaRutinaRepository.findById(id);

        if (diaExistente.isPresent()) {
            DiaRutina diaRutina = diaExistente.get();
            List<Ejercicio> ejercicios = ejercicioRepository.findAllById(ejercicioIds);

            diaRutina.setEjercicios(ejercicios);

            diaActualizado = Optional.of(diaRutinaRepository.save(diaRutina));
        }

        return diaActualizado;
    }

    /**
     * Obtiene el identificador de la rutina asociada a un día de rutina.
     *
     * @param diaRutina día de rutina del que se quiere obtener la rutina.
     * @return identificador de la rutina, o {@code null} si no tiene rutina asociada.
     */
    private Long obtenerRutinaId(DiaRutina diaRutina) {
        Long rutinaId = null;

        if (diaRutina.getRutina() != null) {
            rutinaId = diaRutina.getRutina().getId();
        }

        return rutinaId;
    }

    /**
     * Reordena los días de una rutina para que mantengan una numeración consecutiva.
     *
     * <p>Se utiliza después de crear o borrar días, evitando huecos en el campo
     * {@code ordenDia}.</p>
     *
     * @param rutinaId identificador de la rutina cuyos días se quieren reordenar.
     */
    private void reordenarDiasRutina(Long rutinaId) {
        if (rutinaId != null) {
            List<DiaRutina> diasRutina = diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(rutinaId);

            for (int i = 0; i < diasRutina.size(); i++) {
                DiaRutina diaRutina = diasRutina.get(i);
                diaRutina.setOrdenDia(i + 1);
                diaRutinaRepository.save(diaRutina);
            }
        }
    }

    /**
     * Actualiza el número de días semanales de una rutina.
     *
     * <p>El valor se calcula contando los días de rutina asociados. Así se evita
     * que el campo {@code diasSemana} quede desactualizado después de crear o
     * borrar días.</p>
     *
     * @param rutinaId identificador de la rutina que se quiere actualizar.
     */
    private void actualizarDiasSemana(Long rutinaId) {
        if (rutinaId != null) {
            Optional<Rutina> rutinaExistente = rutinaRepository.findById(rutinaId);

            if (rutinaExistente.isPresent()) {
                Rutina rutina = rutinaExistente.get();
                List<DiaRutina> diasRutina = diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(rutinaId);

                rutina.setDiasSemana(diasRutina.size());
                rutinaRepository.save(rutina);
            }
        }
    }
}
