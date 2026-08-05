package com.gymbook.controller;

import com.gymbook.entity.Rutina;
import com.gymbook.service.RutinaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST encargado de gestionar las peticiones HTTP relacionadas
 * con las rutinas.
 *
 * <p>Expone los endpoints CRUD de la entidad {@link Rutina} bajo la ruta
 * {@code /api/v1/rutinas}. La lógica de negocio se delega en
 * {@link RutinaService}.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@RestController
@RequestMapping("/api/v1/rutinas")
public class RutinaController {

    private final RutinaService rutinaService;

    /**
     * Crea el controlador con el servicio de rutinas.
     *
     * @param rutinaService servicio encargado de gestionar rutinas.
     */
    public RutinaController(RutinaService rutinaService) {
        this.rutinaService = rutinaService;
    }

    /**
     * Obtiene todas las rutinas registradas.
     *
     * @return respuesta HTTP 200 con la lista completa de rutinas.
     */
    @GetMapping
    public ResponseEntity<List<Rutina>> findAll() {
        return ResponseEntity.ok(rutinaService.findAll());
    }

    /**
     * Obtiene una rutina por su identificador.
     *
     * @param id identificador de la rutina.
     * @return respuesta HTTP 200 con la rutina si existe,
     *         o HTTP 404 si no se encuentra.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Rutina> findById(@PathVariable Long id) {
        ResponseEntity<Rutina> respuesta;
        Optional<Rutina> rutina = rutinaService.findById(id);

        if (rutina.isPresent()) {
            respuesta = ResponseEntity.ok(rutina.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Crea una nueva rutina.
     *
     * @param rutina datos de la rutina recibidos en el cuerpo de la petición.
     * @return respuesta HTTP 201 con la rutina creada.
     */
    @PostMapping
    public ResponseEntity<Rutina> create(@RequestBody Rutina rutina) {
        Rutina rutinaCreada = rutinaService.create(rutina);
        return ResponseEntity.status(HttpStatus.CREATED).body(rutinaCreada);
    }

    /**
     * Actualiza una rutina existente.
     *
     * @param id identificador de la rutina que se quiere actualizar.
     * @param rutina nuevos datos de la rutina.
     * @return respuesta HTTP 200 con la rutina actualizada,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Rutina> update(@PathVariable Long id, @RequestBody Rutina rutina) {
        ResponseEntity<Rutina> respuesta;
        Optional<Rutina> rutinaActualizada = rutinaService.update(id, rutina);

        if (rutinaActualizada.isPresent()) {
            respuesta = ResponseEntity.ok(rutinaActualizada.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Elimina una rutina por su identificador.
     *
     * @param id identificador de la rutina que se quiere eliminar.
     * @return respuesta HTTP 204 si se elimina correctamente,
     *         o HTTP 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ResponseEntity<Void> respuesta;
        boolean eliminado = rutinaService.delete(id);

        if (eliminado) {
            respuesta = ResponseEntity.noContent().build();
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}