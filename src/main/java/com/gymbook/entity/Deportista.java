package com.gymbook.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un deportista dentro de GymBook.
 *
 * <p>Un deportista puede aportar rutinas a la biblioteca de la aplicación.
 * También puede existir como usuario de referencia para consultar rutinas
 * y registrar aportaciones dentro del sistema.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@JsonPropertyOrder({
        "id",
        "nombre",
        "email",
        "nivel"
})
@Entity
@Table(name = "deportistas")
public class Deportista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String email;

    private String nivel;

    @JsonIgnore
    @OneToMany(mappedBy = "deportista")
    private List<Rutina> rutinas = new ArrayList<>();

    /**
     * Crea un deportista vacío.
     *
     * <p>Constructor requerido por JPA para poder crear objetos de la entidad
     * al recuperar datos desde la base de datos.</p>
     */
    public Deportista() {
    }

    /**
     * Obtiene el identificador del deportista.
     *
     * @return identificador único del deportista.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del deportista.
     *
     * @param id identificador único del deportista.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre o alias del deportista.
     *
     * @return nombre del deportista.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre o alias del deportista.
     *
     * @param nombre nombre del deportista.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo electrónico del deportista.
     *
     * @return correo electrónico del deportista.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Asigna el correo electrónico del deportista.
     *
     * @param email correo electrónico del deportista.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene el nivel del deportista.
     *
     * @return nivel del deportista.
     */
    public String getNivel() {
        return nivel;
    }

    /**
     * Asigna el nivel del deportista.
     *
     * @param nivel nivel del deportista.
     */
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    /**
     * Obtiene las rutinas aportadas por el deportista.
     *
     * @return lista de rutinas asociadas al deportista.
     */
    public List<Rutina> getRutinas() {
        return rutinas;
    }

    /**
     * Asigna la lista de rutinas del deportista.
     *
     * @param rutinas lista de rutinas asociadas al deportista.
     */
    public void setRutinas(List<Rutina> rutinas) {
        this.rutinas = rutinas;
    }

    /**
     * Añade una rutina al deportista y actualiza la relación en ambos lados.
     *
     * @param rutina rutina que se asocia al deportista.
     */
    public void addRutina(Rutina rutina) {
        rutinas.add(rutina);
        rutina.setDeportista(this);
    }

    /**
     * Elimina una rutina del deportista y rompe la relación en ambos lados.
     *
     * @param rutina rutina que se desasocia del deportista.
     */
    public void removeRutina(Rutina rutina) {
        rutinas.remove(rutina);
        rutina.setDeportista(null);
    }
}