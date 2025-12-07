/**
 * Clase Tarea
 *
 * Esta clase representa una tarea en el sistema de gestión de tareas.
 * Utiliza anotaciones de JPA para mapear la entidad a una tabla en la base de datos
 * y Lombok para reducir el código boilerplate.
 *
 * @author Juan Azahid Tapia Vigil
 * @version 1.0
 * @since 2025-12-06
 */
package com.ejemplo.Tareas;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

/**
 * Clase que modela una tarea en el sistema.
 *
 * Esta clase es una entidad JPA que se mapea a una tabla en la base de datos.
 * Contiene información básica sobre una tarea como su título, descripción
 * y estado de realización.
 *
 * <p>Utiliza la anotación {@code @Data} de Lombok para generar automáticamente
 * los métodos getters, setters, toString, equals y hashCode.</p>
 */
@Data
@Entity
public class Tarea {

    /**
     * Identificador único de la tarea.
     *
     * Este campo es la clave primaria de la entidad y se genera automáticamente
     * mediante una estrategia de autoincremento.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTarea;

    /**
     * Título de la tarea.
     *
     * Representa el nombre o descripción breve de la tarea.
     */
    private String titulo;

    /**
     * Descripción detallada de la tarea.
     *
     * Contiene información adicional sobre lo que implica la tarea.
     */
    private String description;

    /**
     * Estado de realización de la tarea.
     *
     * Indica si la tarea ha sido completada (true) o no (false).
     */
    private Boolean realizada;

    /**
     * Constructor por defecto.
     *
     * Este constructor es necesario para JPA y no debe ser eliminado.
     */
    public Tarea() {}

    /**
     * Constructor con parámetros.
     *
     * Crea una nueva instancia de Tarea con los valores especificados.
     *
     * @param titulo Título de la tarea
     * @param description Descripción de la tarea
     * @param realizada Estado de realización de la tarea
     */
    public Tarea(String titulo, String description, Boolean realizada) {
        this.titulo = titulo;
        this.description = description;
        this.realizada = realizada;
    }

    /**
     * Devuelve una representación en cadena de la tarea.
     *
     * <p>Este método sobrescribe el método toString de Object para devolver
     * solo el título de la tarea, lo que es útil para mostrar en interfaces gráficas.
     *
     * @return El título de la tarea
     */
    @Override
    public String toString() {
        return titulo;
    }

    /**
     * Devuelve el estado de realización de la tarea.
     *
     * Este método es redundante con el getter generado por Lombok,
     * pero se incluye explícitamente para mayor claridad en el código.
     *
     * @return El estado de realización de la tarea
     */
    public Boolean getRealizada() {
        return realizada;
    }
}