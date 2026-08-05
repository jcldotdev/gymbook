package com.gymbook.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un día concreto dentro de una {@link Rutina}.
 *
 * <p>Cada día pertenece a una única rutina y contiene una lista de
 * ejercicios asociados. Esta entidad permite dividir una rutina en sesiones
 * concretas, por ejemplo "Torso A", "Pierna B" o "Cardio suave".</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@JsonPropertyOrder({
        "id",
        "nombre",
        "ordenDia",
        "descripcion",
        "rutina",
        "ejercicios"
})
@Entity
@Table(name = "dias_rutina")
public class DiaRutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private int ordenDia;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "rutina_id")
    private Rutina rutina;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "dia_rutina_ejercicio",
            joinColumns = @JoinColumn(name = "dia_rutina_id"),
            inverseJoinColumns = @JoinColumn(name = "ejercicio_id")
    )
    private List<Ejercicio> ejercicios = new ArrayList<>();

    /**
     * Crea un día de rutina vacío.
     *
     * <p>Constructor requerido por JPA para poder crear instancias de la entidad
     * al recuperar datos desde la base de datos.</p>
     */
    public DiaRutina() {
    }

    /**
     * Obtiene el identificador del día de rutina.
     *
     * @return identificador único del día de rutina.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del día de rutina.
     *
     * @param id identificador único del día de rutina.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del día de rutina.
     *
     * @return nombre del día de rutina.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del día de rutina.
     *
     * @param nombre nombre del día de rutina.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el orden del día dentro de la rutina.
     *
     * @return posición del día dentro de la rutina.
     */
    public int getOrdenDia() {
        return ordenDia;
    }

    /**
     * Asigna el orden del día dentro de la rutina.
     *
     * @param ordenDia posición del día dentro de la rutina.
     */
    public void setOrdenDia(int ordenDia) {
        this.ordenDia = ordenDia;
    }

    /**
     * Obtiene la descripción del día de rutina.
     *
     * @return descripción del contenido del día.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Asigna la descripción del día de rutina.
     *
     * @param descripcion descripción del contenido del día.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la rutina a la que pertenece este día.
     *
     * @return rutina asociada al día.
     */
    public Rutina getRutina() {
        return rutina;
    }

    /**
     * Asigna la rutina a la que pertenece este día.
     *
     * @param rutina rutina asociada al día.
     */
    public void setRutina(Rutina rutina) {
        this.rutina = rutina;
    }

    /**
     * Obtiene los ejercicios asociados al día de rutina.
     *
     * @return lista de ejercicios del día.
     */
    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    /**
     * Asigna la lista de ejercicios del día de rutina.
     *
     * @param ejercicios lista de ejercicios del día.
     */
    public void setEjercicios(List<Ejercicio> ejercicios) {
        this.ejercicios = ejercicios;
    }

    /**
     * Añade un ejercicio al día de rutina y actualiza la relación inversa.
     *
     * @param ejercicio ejercicio que se añade al día.
     */
    public void addEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
        ejercicio.getDiasRutina().add(this);
    }

    /**
     * Elimina un ejercicio del día de rutina y actualiza la relación inversa.
     *
     * @param ejercicio ejercicio que se elimina del día.
     */
    public void removeEjercicio(Ejercicio ejercicio) {
        ejercicios.remove(ejercicio);
        ejercicio.getDiasRutina().remove(this);
    }
}