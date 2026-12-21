package com.gymbook.controller;

import com.gymbook.entity.DiaRutina;
import com.gymbook.service.DiaRutinaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST encargado de gestionar las peticiones HTTP relacionadas
 * con los días de rutina.
 *
 * <p>Expone los endpoints CRUD de la entidad {@link DiaRutina} bajo la ruta
 * {@code /api/v1/dias-rutina}. También incluye el endpoint necesario para
 * actualizar la relación muchos a muchos entre días de rutina y ejercicios.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@RestController
@RequestMapping("/api/v1/dias-rutina")
public class DiaRutinaController {

    private final DiaRutinaService diaRutinaService;

    /**
     * Crea el controlador con el servicio de días de rutina.
     *
     * @param diaRutinaService servicio encargado de gestionar días de rutina.
     */
    public DiaRutinaController(DiaRutinaService diaRutinaService) {
        this.diaRutinaService = diaRutinaService;
    }

    /**
     * Obtiene todos los días de rutina registrados.
     *
     * @return respuesta HTTP 200 con la lista completa de días de rutina.
     */
    @GetMapping
    public ResponseEntity<List<DiaRutina>> findAll() {
        return ResponseEntity.ok(diaRutinaService.findAll());
    }

    /** Devuelve los días de una rutina en orden de entrenamiento. */
    @GetMapping(params = "rutinaId")
    public ResponseEntity<List<DiaRutina>> findByRutinaId(@RequestParam Long rutinaId) {
        return ResponseEntity.ok(diaRutinaService.findByRutinaId(rutinaId));
    }

    /**
     * Obtiene un día de rutina por su identificador.
     *
     * @param id identificador del día de rutina.
     * @return respuesta HTTP 200 con el día si existe,
     *         o HTTP 404 si no se encuentra.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DiaRutina> findById(@PathVariable Long id) {
        ResponseEntity<DiaRutina> respuesta;
        Optional<DiaRutina> diaRutina = diaRutinaService.findById(id);

        if (diaRutina.isPresent()) {
            respuesta = ResponseEntity.ok(diaRutina.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Crea un nuevo día de rutina.
     *
     * @param diaRutina datos del día de rutina recibidos en el cuerpo de la petición.
     * @return respuesta HTTP 201 con el día de rutina creado.
     */
    @PostMapping
    public ResponseEntity<DiaRutina> create(@RequestBody DiaRutina diaRutina) {
        DiaRutina diaRutinaCreado = diaRutinaService.create(diaRutina);
        return ResponseEntity.status(HttpStatus.CREATED).body(diaRutinaCreado);
    }

    /**
     * Actualiza un día de rutina existente.
     *
     * @param id identificador del día de rutina que se quiere actualizar.
     * @param diaRutina nuevos datos del día de rutina.
     * @return respuesta HTTP 200 con el día actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DiaRutina> update(@PathVariable Long id, @RequestBody DiaRutina diaRutina) {
        ResponseEntity<DiaRutina> respuesta;
        Optional<DiaRutina> diaRutinaActualizado = diaRutinaService.update(id, diaRutina);

        if (diaRutinaActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(diaRutinaActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Elimina un día de rutina por su identificador.
     *
     * @param id identificador del día de rutina que se quiere eliminar.
     * @return respuesta HTTP 204 si se elimina correctamente,
     *         o HTTP 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ResponseEntity<Void> respuesta;
        boolean eliminado = diaRutinaService.delete(id);

        if (eliminado) {
            respuesta = ResponseEntity.noContent().build();
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Asigna ejercicios a un día de rutina.
     *
     * <p>Recibe una lista de identificadores de ejercicios y actualiza la
     * relación muchos a muchos entre {@link DiaRutina} y los ejercicios
     * seleccionados.</p>
     *
     * @param id identificador del día de rutina.
     * @param ejercicioIds lista de identificadores de ejercicios.
     * @return respuesta HTTP 200 con el día actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}/ejercicios")
    public ResponseEntity<DiaRutina> asignarEjercicios(@PathVariable Long id, @RequestBody List<Long> ejercicioIds) {
        ResponseEntity<DiaRutina> respuesta;
        Optional<DiaRutina> diaRutinaActualizado = diaRutinaService.asignarEjercicios(id, ejercicioIds);

        if (diaRutinaActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(diaRutinaActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}
