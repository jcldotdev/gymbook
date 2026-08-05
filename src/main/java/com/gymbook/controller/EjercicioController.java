package com.gymbook.controller;

import com.gymbook.entity.Ejercicio;
import com.gymbook.service.EjercicioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST encargado de gestionar las peticiones HTTP relacionadas
 * con los ejercicios.
 *
 * <p>Expone los endpoints CRUD de la entidad {@link Ejercicio} bajo la ruta
 * {@code /api/v1/ejercicios}. También incluye el endpoint necesario para
 * actualizar la relación muchos a muchos entre ejercicios y grupos musculares.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@RestController
@RequestMapping("/api/v1/ejercicios")
public class EjercicioController {

    private final EjercicioService ejercicioService;

    /**
     * Crea el controlador con el servicio de ejercicios.
     *
     * @param ejercicioService servicio encargado de gestionar ejercicios.
     */
    public EjercicioController(EjercicioService ejercicioService) {
        this.ejercicioService = ejercicioService;
    }

    /**
     * Obtiene todos los ejercicios registrados.
     *
     * @return respuesta HTTP 200 con la lista completa de ejercicios.
     */
    @GetMapping
    public ResponseEntity<List<Ejercicio>> findAll() {
        return ResponseEntity.ok(ejercicioService.findAll());
    }

    /**
     * Obtiene un ejercicio por su identificador.
     *
     * @param id identificador del ejercicio.
     * @return respuesta HTTP 200 con el ejercicio si existe,
     *         o HTTP 404 si no se encuentra.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Ejercicio> findById(@PathVariable Long id) {
        ResponseEntity<Ejercicio> respuesta;
        Optional<Ejercicio> ejercicio = ejercicioService.findById(id);

        if (ejercicio.isPresent()) {
            respuesta = ResponseEntity.ok(ejercicio.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Crea un nuevo ejercicio.
     *
     * @param ejercicio datos del ejercicio recibidos en el cuerpo de la petición.
     * @return respuesta HTTP 201 con el ejercicio creado.
     */
    @PostMapping
    public ResponseEntity<Ejercicio> create(@RequestBody Ejercicio ejercicio) {
        Ejercicio ejercicioCreado = ejercicioService.create(ejercicio);
        return ResponseEntity.status(HttpStatus.CREATED).body(ejercicioCreado);
    }

    /**
     * Actualiza un ejercicio existente.
     *
     * @param id identificador del ejercicio que se quiere actualizar.
     * @param ejercicio nuevos datos del ejercicio.
     * @return respuesta HTTP 200 con el ejercicio actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Ejercicio> update(@PathVariable Long id, @RequestBody Ejercicio ejercicio) {
        ResponseEntity<Ejercicio> respuesta;
        Optional<Ejercicio> ejercicioActualizado = ejercicioService.update(id, ejercicio);

        if (ejercicioActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(ejercicioActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Elimina un ejercicio por su identificador.
     *
     * @param id identificador del ejercicio que se quiere eliminar.
     * @return respuesta HTTP 204 si se elimina correctamente,
     *         o HTTP 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ResponseEntity<Void> respuesta;
        boolean eliminado = ejercicioService.delete(id);

        if (eliminado) {
            respuesta = ResponseEntity.noContent().build();
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Asigna grupos musculares a un ejercicio.
     *
     * <p>Recibe una lista de identificadores de grupos musculares y actualiza
     * la relación muchos a muchos entre {@link Ejercicio} y los grupos
     * seleccionados.</p>
     *
     * @param id identificador del ejercicio.
     * @param grupoMuscularIds lista de identificadores de grupos musculares.
     * @return respuesta HTTP 200 con el ejercicio actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}/grupos-musculares")
    public ResponseEntity<Ejercicio> asignarGruposMusculares(@PathVariable Long id,
                                                              @RequestBody List<Long> grupoMuscularIds) {
        ResponseEntity<Ejercicio> respuesta;
        Optional<Ejercicio> ejercicioActualizado = ejercicioService.asignarGruposMusculares(id, grupoMuscularIds);

        if (ejercicioActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(ejercicioActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}