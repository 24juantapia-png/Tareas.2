/**
 * Clase TareasServicio
 *
 * Esta clase implementa la lógica de negocio para la gestión de tareas.
 * Actúa como una capa intermedia entre el controlador y el repositorio,
 * proporcionando métodos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * sobre las tareas almacenadas en la base de datos.
 *
 * @author Juan Azahid Tapia Vigil
 * @version 1.0
 * @since 2025-12-06
 */
package com.ejemplo.Tareas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de tareas.
 *
 * Esta clase proporciona los métodos necesarios para realizar operaciones
 * de negocio relacionadas con las tareas. Utiliza la anotación {@code @Service}
 * de Spring para ser gestionada como un bean de servicio en el contexto de la aplicación.
 *
 * La clase interactúa con el repositorio de tareas ({@link TareasRepositorio})
 * para realizar operaciones de persistencia en la base de datos.
 */
@Service
public class TareasServicio {

    /**
     * Repositorio de tareas inyectado por Spring.
     *
     * Este campo se utiliza para acceder a las operaciones de persistencia
     * relacionadas con las tareas en la base de datos.
     */
    @Autowired
    private TareasRepositorio tareasRepositorio;

    /**
     * Obtiene todas las tareas almacenadas en la base de datos.
     *
     * Este método recupera una lista de todas las tareas almacenadas en la base de datos.
     *
     * @return Una lista de todas las tareas
     */
    public List<Tarea> findAll() {
        return tareasRepositorio.findAll();
    }

    /**
     * Guarda una tarea en la base de datos.
     *
     * Este método guarda una tarea en la base de datos. Si la tarea ya existe,
     * se actualizará; de lo contrario, se creará una nueva entrada.
     *
     * @param tarea La tarea a guardar
     */
    public void save(Tarea tarea) {
        tareasRepositorio.save(tarea);
    }

    /**
     * Elimina una tarea de la base de datos.
     *
     * <p>Este método elimina una tarea de la base de datos utilizando su identificador único.</p>
     *
     * @param idTarea El identificador único de la tarea a eliminar
     */
    public void delete(Long idTarea) {
        tareasRepositorio.deleteById(idTarea);
    }

    /**
     * Busca una tarea por su identificador único.
     *
     * Este método recupera una tarea de la base de datos utilizando su identificador único.
     * Si la tarea no se encuentra, lanza una excepción.
     *
     * @param idTarea El identificador único de la tarea a buscar
     * @return La tarea encontrada
     * @throws RuntimeException Si la tarea no se encuentra
     */
    public Tarea findById(Long idTarea) {
        return tareasRepositorio.findById(idTarea)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    /**
     * Actualiza una tarea existente en la base de datos.
     *
     * Este método actualiza los datos de una tarea existente en la base de datos.
     * Primero recupera la tarea existente utilizando su identificador único,
     * luego actualiza sus propiedades con los valores de la tarea actualizada
     * y finalmente guarda los cambios en la base de datos.
     *
     * @param idTarea El identificador único de la tarea a actualizar
     * @param tareaActualizada La tarea con los datos actualizados
     */
    public void update(Long idTarea, Tarea tareaActualizada) {
        Tarea tareaExistente = findById(idTarea);
        tareaExistente.setTitulo(tareaActualizada.getTitulo());
        tareaExistente.setDescription(tareaActualizada.getDescription());
        tareaExistente.setRealizada(tareaActualizada.getRealizada());
        tareasRepositorio.save(tareaExistente);
    }
}