package com.gymbook.controller;

import com.gymbook.entity.Deportista;
import com.gymbook.service.DeportistaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST encargado de gestionar las peticiones HTTP relacionadas
 * con los deportistas.
 *
 * <p>Expone los endpoints CRUD de la entidad {@link Deportista} bajo la ruta
 * {@code /api/v1/deportistas}. El controlador no accede directamente a la base
 * de datos, sino que delega la lógica en {@link DeportistaService}.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@RestController
@RequestMapping("/api/v1/deportistas")
public class DeportistaController {

    private final DeportistaService deportistaService;

    /**
     * Crea el controlador con el servicio de deportistas.
     *
     * @param deportistaService servicio encargado de gestionar deportistas.
     */
    public DeportistaController(DeportistaService deportistaService) {
        this.deportistaService = deportistaService;
    }

    /**
     * Obtiene todos los deportistas registrados.
     *
     * @return respuesta HTTP 200 con la lista completa de deportistas.
     */
    @GetMapping
    public ResponseEntity<List<Deportista>> findAll() {
        return ResponseEntity.ok(deportistaService.findAll());
    }

    /**
     * Obtiene un deportista por su identificador.
     *
     * @param id identificador del deportista.
     * @return respuesta HTTP 200 con el deportista si existe,
     *         o HTTP 404 si no se encuentra.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Deportista> findById(@PathVariable Long id) {
        ResponseEntity<Deportista> respuesta;
        Optional<Deportista> deportista = deportistaService.findById(id);

        if (deportista.isPresent()) {
            respuesta = ResponseEntity.ok(deportista.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Crea un nuevo deportista.
     *
     * @param deportista datos del deportista recibidos en el cuerpo de la petición.
     * @return respuesta HTTP 201 con el deportista creado.
     */
    @PostMapping
    public ResponseEntity<Deportista> create(@RequestBody Deportista deportista) {
        Deportista deportistaCreado = deportistaService.create(deportista);
        return ResponseEntity.status(HttpStatus.CREATED).body(deportistaCreado);
    }

    /**
     * Actualiza un deportista existente.
     *
     * @param id identificador del deportista que se quiere actualizar.
     * @param deportista nuevos datos del deportista.
     * @return respuesta HTTP 200 con el deportista actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Deportista> update(@PathVariable Long id, @RequestBody Deportista deportista) {
        ResponseEntity<Deportista> respuesta;
        Optional<Deportista> deportistaActualizado = deportistaService.update(id, deportista);

        if (deportistaActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(deportistaActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Elimina un deportista por su identificador.
     *
     * <p>Si el deportista tiene rutinas asociadas, el servicio se encarga
     * de conservarlas como rutinas generales antes de borrar el deportista.</p>
     *
     * @param id identificador del deportista que se quiere eliminar.
     * @return respuesta HTTP 204 si se elimina correctamente,
     *         o HTTP 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ResponseEntity<Void> respuesta;
        boolean eliminado = deportistaService.delete(id);

        if (eliminado) {
            respuesta = ResponseEntity.noContent().build();
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}