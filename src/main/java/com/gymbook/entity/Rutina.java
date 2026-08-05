package com.gymbook.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una rutina de entrenamiento dentro de GymBook.
 *
 * <p>Una rutina puede ser general de la biblioteca o estar asociada
 * a un deportista concreto. Cada rutina se divide en varios días
 * de entrenamiento mediante la entidad {@link DiaRutina}.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@JsonPropertyOrder({
        "id",
        "nombre",
        "objetivo",
        "diasSemana",
        "deportista"
})
@Entity
@Table(name = "rutinas")
public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String objetivo;

    private int diasSemana;

    @ManyToOne
    @JoinColumn(name = "deportista_id", nullable = true)
    private Deportista deportista;

    @JsonIgnore
    @OneToMany(mappedBy = "rutina", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiaRutina> dias = new ArrayList<>();

    /**
     * Crea una rutina vacía.
     *
     * <p>Constructor requerido por JPA para poder instanciar la entidad
     * al recuperar información desde la base de datos.</p>
     */
    public Rutina() {
    }

    /**
     * Obtiene el identificador de la rutina.
     *
     * @return identificador único de la rutina.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador de la rutina.
     *
     * @param id identificador único de la rutina.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre de la rutina.
     *
     * @return nombre de la rutina.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre de la rutina.
     *
     * @param nombre nombre de la rutina.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el objetivo principal de la rutina.
     *
     * @return objetivo de la rutina.
     */
    public String getObjetivo() {
        return objetivo;
    }

    /**
     * Asigna el objetivo principal de la rutina.
     *
     * @param objetivo objetivo de la rutina.
     */
    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    /**
     * Obtiene el número de días semanales de la rutina.
     *
     * @return número de días de entrenamiento por semana.
     */
    public int getDiasSemana() {
        return diasSemana;
    }

    /**
     * Asigna el número de días semanales de la rutina.
     *
     * @param diasSemana número de días de entrenamiento por semana.
     */
    public void setDiasSemana(int diasSemana) {
        this.diasSemana = diasSemana;
    }

    /**
     * Obtiene el deportista asociado a la rutina.
     *
     * <p>Puede devolver {@code null} si se trata de una rutina general
     * de la biblioteca de GymBook.</p>
     *
     * @return deportista asociado a la rutina, o {@code null} si no tiene.
     */
    public Deportista getDeportista() {
        return deportista;
    }

    /**
     * Asigna el deportista asociado a la rutina.
     *
     * @param deportista deportista que aporta la rutina, o {@code null}
     *                   si la rutina es general.
     */
    public void setDeportista(Deportista deportista) {
        this.deportista = deportista;
    }

    /**
     * Obtiene los días que forman la rutina.
     *
     * @return lista de días de rutina.
     */
    public List<DiaRutina> getDias() {
        return dias;
    }

    /**
     * Asigna la lista de días de la rutina.
     *
     * @param dias lista de días de rutina.
     */
    public void setDias(List<DiaRutina> dias) {
        this.dias = dias;
    }

    /**
     * Añade un día a la rutina y actualiza la relación en ambos lados.
     *
     * @param diaRutina día que se añade a la rutina.
     */
    public void addDia(DiaRutina diaRutina) {
        dias.add(diaRutina);
        diaRutina.setRutina(this);
    }

    /**
     * Elimina un día de la rutina y rompe la relación en ambos lados.
     *
     * @param diaRutina día que se elimina de la rutina.
     */
    public void removeDia(DiaRutina diaRutina) {
        dias.remove(diaRutina);
        diaRutina.setRutina(null);
    }
}