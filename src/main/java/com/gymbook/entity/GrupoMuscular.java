package com.gymbook.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un grupo muscular usado para clasificar ejercicios.
 *
 * <p>Un grupo muscular puede estar asociado a muchos ejercicios. Esta entidad
 * permite filtrar y entender mejor qué zona del cuerpo trabaja cada ejercicio
 * dentro del catálogo de GymBook.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@JsonPropertyOrder({
        "id",
        "nombre",
        "descripcion"
})
@Entity
@Table(name = "grupos_musculares")
public class GrupoMuscular {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    @JsonIgnore
    @ManyToMany(mappedBy = "gruposMusculares")
    private List<Ejercicio> ejercicios = new ArrayList<>();

    /**
     * Crea un grupo muscular vacío.
     *
     * <p>Constructor requerido por JPA para poder crear instancias de la entidad
     * al recuperar datos desde la base de datos.</p>
     */
    public GrupoMuscular() {
    }

    /**
     * Obtiene el identificador del grupo muscular.
     *
     * @return identificador único del grupo muscular.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del grupo muscular.
     *
     * @param id identificador único del grupo muscular.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del grupo muscular.
     *
     * @return nombre del grupo muscular.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del grupo muscular.
     *
     * @param nombre nombre del grupo muscular.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción del grupo muscular.
     *
     * @return descripción del grupo muscular.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Asigna la descripción del grupo muscular.
     *
     * @param descripcion descripción del grupo muscular.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene los ejercicios asociados al grupo muscular.
     *
     * @return lista de ejercicios asociados.
     */
    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    /**
     * Asigna los ejercicios asociados al grupo muscular.
     *
     * @param ejercicios lista de ejercicios asociados.
     */
    public void setEjercicios(List<Ejercicio> ejercicios) {
        this.ejercicios = ejercicios;
    }
}