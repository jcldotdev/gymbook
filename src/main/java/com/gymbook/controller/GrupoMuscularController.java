package com.gymbook.controller;

import com.gymbook.entity.GrupoMuscular;
import com.gymbook.service.GrupoMuscularService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST encargado de gestionar las peticiones HTTP relacionadas
 * con los grupos musculares.
 *
 * <p>Expone los endpoints CRUD de la entidad {@link GrupoMuscular} bajo la ruta
 * {@code /api/v1/grupos-musculares}. El controlador delega la lógica en
 * {@link GrupoMuscularService} y se limita a construir las respuestas HTTP.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@RestController
@RequestMapping("/api/v1/grupos-musculares")
public class GrupoMuscularController {

    private final GrupoMuscularService grupoMuscularService;

    /**
     * Crea el controlador con el servicio de grupos musculares.
     *
     * @param grupoMuscularService servicio encargado de gestionar grupos musculares.
     */
    public GrupoMuscularController(GrupoMuscularService grupoMuscularService) {
        this.grupoMuscularService = grupoMuscularService;
    }

    /**
     * Obtiene todos los grupos musculares registrados.
     *
     * @return respuesta HTTP 200 con la lista completa de grupos musculares.
     */
    @GetMapping
    public ResponseEntity<List<GrupoMuscular>> findAll() {
        return ResponseEntity.ok(grupoMuscularService.findAll());
    }

    /**
     * Obtiene un grupo muscular por su identificador.
     *
     * @param id identificador del grupo muscular.
     * @return respuesta HTTP 200 con el grupo muscular si existe,
     *         o HTTP 404 si no se encuentra.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GrupoMuscular> findById(@PathVariable Long id) {
        ResponseEntity<GrupoMuscular> respuesta;
        Optional<GrupoMuscular> grupoMuscular = grupoMuscularService.findById(id);

        if (grupoMuscular.isPresent()) {
            respuesta = ResponseEntity.ok(grupoMuscular.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Crea un nuevo grupo muscular.
     *
     * @param grupoMuscular datos del grupo muscular recibidos en el cuerpo de la petición.
     * @return respuesta HTTP 201 con el grupo muscular creado.
     */
    @PostMapping
    public ResponseEntity<GrupoMuscular> create(@RequestBody GrupoMuscular grupoMuscular) {
        GrupoMuscular grupoMuscularCreado = grupoMuscularService.create(grupoMuscular);
        return ResponseEntity.status(HttpStatus.CREATED).body(grupoMuscularCreado);
    }

    /**
     * Actualiza un grupo muscular existente.
     *
     * @param id identificador del grupo muscular que se quiere actualizar.
     * @param grupoMuscular nuevos datos del grupo muscular.
     * @return respuesta HTTP 200 con el grupo muscular actualizado,
     *         o HTTP 404 si no se encuentra.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GrupoMuscular> update(@PathVariable Long id,
                                                 @RequestBody GrupoMuscular grupoMuscular) {
        ResponseEntity<GrupoMuscular> respuesta;
        Optional<GrupoMuscular> grupoMuscularActualizado = grupoMuscularService.update(id, grupoMuscular);

        if (grupoMuscularActualizado.isPresent()) {
            respuesta = ResponseEntity.ok(grupoMuscularActualizado.get());
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }

    /**
     * Elimina un grupo muscular por su identificador.
     *
     * <p>Si el grupo muscular está asociado a ejercicios, la base de datos
     * puede impedir el borrado para mantener la integridad referencial.</p>
     *
     * @param id identificador del grupo muscular que se quiere eliminar.
     * @return respuesta HTTP 204 si se elimina correctamente,
     *         o HTTP 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ResponseEntity<Void> respuesta;
        boolean eliminado = grupoMuscularService.delete(id);

        if (eliminado) {
            respuesta = ResponseEntity.noContent().build();
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}