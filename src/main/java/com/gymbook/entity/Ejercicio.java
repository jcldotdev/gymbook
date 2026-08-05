package com.gymbook.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un ejercicio disponible en el catálogo de GymBook.
 *
 * <p>Un ejercicio puede formar parte de distintos días de rutina y puede estar
 * asociado a varios grupos musculares. Esta entidad permite reutilizar un mismo
 * ejercicio en muchas rutinas sin tener que duplicarlo.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@JsonPropertyOrder({
        "id",
        "nombre",
        "descripcion",
        "tipo",
        "dificultad",
        "gruposMusculares"
})
@Entity
@Table(name = "ejercicios")
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    private String tipo;

    private String dificultad;

    @JsonIgnore
    @ManyToMany(mappedBy = "ejercicios")
    private List<DiaRutina> diasRutina = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "ejercicio_grupo_muscular",
            joinColumns = @JoinColumn(name = "ejercicio_id"),
            inverseJoinColumns = @JoinColumn(name = "grupo_muscular_id")
    )
    private List<GrupoMuscular> gruposMusculares = new ArrayList<>();

    /**
     * Crea un ejercicio vacío.
     *
     * <p>Constructor requerido por JPA para poder instanciar la entidad
     * al recuperar información desde la base de datos.</p>
     */
    public Ejercicio() {
    }

    /**
     * Obtiene el identificador del ejercicio.
     *
     * @return identificador único del ejercicio.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del ejercicio.
     *
     * @param id identificador único del ejercicio.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del ejercicio.
     *
     * @return nombre del ejercicio.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del ejercicio.
     *
     * @param nombre nombre del ejercicio.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción del ejercicio.
     *
     * @return descripción del ejercicio.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Asigna la descripción del ejercicio.
     *
     * @param descripcion descripción del ejercicio.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el tipo de ejercicio.
     *
     * <p>Por ejemplo: fuerza, cardio o movilidad.</p>
     *
     * @return tipo de ejercicio.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Asigna el tipo de ejercicio.
     *
     * @param tipo tipo de ejercicio.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene la dificultad del ejercicio.
     *
     * @return dificultad del ejercicio.
     */
    public String getDificultad() {
        return dificultad;
    }

    /**
     * Asigna la dificultad del ejercicio.
     *
     * @param dificultad dificultad del ejercicio.
     */
    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    /**
     * Obtiene los días de rutina en los que aparece el ejercicio.
     *
     * @return lista de días de rutina asociados al ejercicio.
     */
    public List<DiaRutina> getDiasRutina() {
        return diasRutina;
    }

    /**
     * Asigna los días de rutina asociados al ejercicio.
     *
     * @param diasRutina lista de días de rutina asociados.
     */
    public void setDiasRutina(List<DiaRutina> diasRutina) {
        this.diasRutina = diasRutina;
    }

    /**
     * Obtiene los grupos musculares asociados al ejercicio.
     *
     * @return lista de grupos musculares del ejercicio.
     */
    public List<GrupoMuscular> getGruposMusculares() {
        return gruposMusculares;
    }

    /**
     * Asigna los grupos musculares asociados al ejercicio.
     *
     * @param gruposMusculares lista de grupos musculares del ejercicio.
     */
    public void setGruposMusculares(List<GrupoMuscular> gruposMusculares) {
        this.gruposMusculares = gruposMusculares;
    }

    /**
     * Añade un grupo muscular al ejercicio y actualiza la relación inversa.
     *
     * @param grupoMuscular grupo muscular que se asocia al ejercicio.
     */
    public void addGrupoMuscular(GrupoMuscular grupoMuscular) {
        gruposMusculares.add(grupoMuscular);
        grupoMuscular.getEjercicios().add(this);
    }

    /**
     * Elimina un grupo muscular del ejercicio y actualiza la relación inversa.
     *
     * @param grupoMuscular grupo muscular que se desasocia del ejercicio.
     */
    public void removeGrupoMuscular(GrupoMuscular grupoMuscular) {
        gruposMusculares.remove(grupoMuscular);
        grupoMuscular.getEjercicios().remove(this);
    }
}