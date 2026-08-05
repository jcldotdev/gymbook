package com.gymbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación GymBook.
 *
 * <p>Se encarga de iniciar el contexto de Spring Boot y cargar los componentes
 * principales de la aplicación, como controladores, servicios, repositorios,
 * entidades y carga inicial de datos.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@SpringBootApplication
public class GymbookApplication {

    /**
     * Crea la clase principal de la aplicación.
     *
     * <p>Constructor requerido por JavaDoc para documentar el constructor público
     * generado por defecto.</p>
     */
    public GymbookApplication() {
    }

    /**
     * Punto de entrada principal de GymBook.
     *
     * @param args argumentos recibidos al ejecutar la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(GymbookApplication.class, args);
    }
}