/**
 * Clase TareasControlador
 *
 * Esta clase actúa como controlador para la interfaz gráfica de usuario de la aplicación de gestión de tareas.
 * Utiliza anotaciones de FXML para vincular los elementos de la interfaz con el código Java,
 * y Spring para la inyección de dependencias.
 *
 * @author Juan Azahid Tapia Vigil
 * @version 1.0
 * @since 2025-12-06
 */
package com.ejemplo.Tareas;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import net.rgielen.fxweaver.core.FxmlView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Controlador para la vista de gestión de tareas.
 *
 * Esta clase gestiona la lógica de la interfaz gráfica de usuario para la aplicación de gestión de tareas.
 * Se encarga de manejar los eventos de los controles de la interfaz, sincronizar los datos entre la vista y el modelo,
 * y gestionar las operaciones CRUD (Crear, Leer, Actualizar, Eliminar) de las tareas.
 *
 * Utiliza la anotación {@code @Component} de Spring para ser gestionada como un bean en el contexto de la aplicación,
 * y la anotación {@code @FxmlView} para vincular este controlador con el archivo FXML correspondiente.
 */
@Component
@FxmlView("/tareasvista.fxml")
public class TareasControlador {

    /**
     * Servicio de tareas inyectado por Spring.
     *
     * Este campo se utiliza para acceder a las operaciones de negocio relacionadas con las tareas.
     */
    @Autowired
    private TareasServicio tareasServicio;

    /**
     * Lista de tareas en la interfaz gráfica.
     *
     * Este campo representa el control ListView que muestra la lista de tareas.
     */
    @FXML
    private ListView<Tarea> lstVwListaDeTareas;

    /**
     * Campo de texto para el título de la tarea.
     *
     * Este campo representa el control TextField donde se muestra y edita el título de la tarea.
     */
    @FXML
    private TextField txtFldTitulo;

    /**
     * Área de texto para la descripción de la tarea.
     *
     * Este campo representa el control TextArea donde se muestra y edita la descripción de la tarea.
     */
    @FXML
    private TextArea txtArDescripcion;

    /**
     * Casilla de verificación para el estado de la tarea.
     *
     * Este campo representa el control CheckBox que indica si la tarea está realizada.
     */
    @FXML
    private CheckBox chkBxRealizada;

    /**
     * Botón para crear una nueva tarea.
     *
     * Este campo representa el control Button que permite crear una nueva tarea.
     */
    @FXML
    private Button btnNuevaTarea;

    /**
     * Botón para modificar una tarea.
     *
     * Este campo representa el control Button que permite modificar la tarea seleccionada.
     */
    @FXML
    private Button btnModificar;

    /**
     * Botón para eliminar una tarea.
     *
     * Este campo representa el control Button que permite eliminar la tarea seleccionada.
     * */

    @FXML
    private Button btnEliminar;
    /**
     * Botón para guardar los cambios de una tarea.
     *
     * Este campo representa el control Button que permite guardar los cambios realizados en una tarea.
     */
    @FXML
    private Button btnGuardar;

    /**
     * Botón para salir de la aplicación.
     *
     * Este campo representa el control Button que permite cerrar la aplicación.
     */
    @FXML
    private Button btnSalir;

    /**
     * ComboBox para filtrar tareas por estado.
     *
     * Este campo representa el control ComboBox que permite filtrar las tareas por su estado (Todas, Completadas, Pendientes).
     */
    @FXML
    private ComboBox<String> cmbFiltroEstado;

    /**
     * Campo de texto para buscar tareas por título.
     *
     * Este campo representa el control TextField donde se ingresa el texto para buscar tareas por su título.
     */
    @FXML
    private TextField txtBuscarTitulo;

    /**
     * Botón para buscar tareas.
     *
     * Este campo representa el control Button que permite buscar tareas por su título.
     */
    @FXML
    private Button btnBuscar;

    /**
     * Botón para ordenar tareas por título.
     *
     * Este campo representa el control Button que permite ordenar las tareas alfabéticamente por su título.
     */
    @FXML
    private Button btnOrdenarPorTitulo;

    /**
     * Lista observable de tareas.
     *
     * Esta lista se utiliza para mantener sincronizados los datos entre la vista y el modelo.
     */
    private ObservableList<Tarea> observableList;

    /**
     * Método de inicialización del controlador.
     *
     * Este método se ejecuta automáticamente cuando se carga el archivo FXML asociado.
     * Se utiliza para inicializar los componentes de la interfaz y configurar los listeners necesarios.
     */
    @FXML
    public void initialize() {
        // Inicializar la lista observable
        observableList = FXCollections.observableArrayList();
        lstVwListaDeTareas.setItems(observableList);

        // Configurar ComboBox de filtro
        cmbFiltroEstado.getItems().addAll("Todas", "Completadas", "Pendientes");
        cmbFiltroEstado.setValue("Todas");

        // Cargar tareas iniciales
        List<Tarea> tareasIniciales = tareasServicio.findAll();
        observableList.addAll(tareasIniciales);

        // Configurar ListChangeListener para sincronizar cambios con la base de datos
        observableList.addListener((ListChangeListener<Tarea>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    for (Tarea tarea : change.getAddedSubList()) {
                        tareasServicio.save(tarea);
                    }
                } else if (change.wasRemoved()) {
                    for (Tarea tarea : change.getRemoved()) {
                        tareasServicio.delete(tarea.getIdTarea());
                    }
                } else if (change.wasUpdated()) {
                    for (int i = change.getFrom(); i < change.getTo(); i++) {
                        Tarea tarea = observableList.get(i);
                        tareasServicio.update(tarea.getIdTarea(), tarea);
                    }
                }
            }
        });

        // Configurar listener para la selección de tareas
        lstVwListaDeTareas.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldValue, newValue) -> mostrarDetallesTarea(newValue)
        );

        // Configurar listener para el filtro por estado
        cmbFiltroEstado.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldValue, newValue) -> filtrarTareasPorEstado(newValue)
        );
    }

    /**
     * Maneja el evento de crear una nueva tarea.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Nueva Tarea".
     * Crea una nueva tarea con valores por defecto y la agrega a la lista observable.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnNuevaTarea(ActionEvent event) {
        Tarea nuevaTarea = new Tarea("Nueva Tarea", "", false);
        observableList.add(nuevaTarea);
        lstVwListaDeTareas.getSelectionModel().select(nuevaTarea);
        habilitarEdicion(true);
    }

    /**
     * Maneja el evento de modificar una tarea.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Modificar".
     * Habilita los controles de edición para modificar la tarea seleccionada.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnModificar(ActionEvent event) {
        habilitarEdicion(true);
    }

    /**
     * Maneja el evento de eliminar una tarea.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Eliminar".
     * Elimina la tarea seleccionada de la lista observable después de confirmar la acción.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnEliminar(ActionEvent event) {
        Tarea tareaSeleccionada = lstVwListaDeTareas.getSelectionModel().getSelectedItem();
        if (tareaSeleccionada != null && confirmarAccion("Eliminar tarea")) {
            observableList.remove(tareaSeleccionada);
        }
    }

    /**
     * Maneja el evento de guardar los cambios de una tarea.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Guardar".
     * Actualiza los datos de la tarea seleccionada con los valores ingresados en los controles.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnGuardar(ActionEvent event) {
        Tarea tareaSeleccionada = lstVwListaDeTareas.getSelectionModel().getSelectedItem();
        if (tareaSeleccionada != null) {
            tareaSeleccionada.setTitulo(txtFldTitulo.getText());
            tareaSeleccionada.setDescription(txtArDescripcion.getText());
            tareaSeleccionada.setRealizada(chkBxRealizada.isSelected());

            int index = observableList.indexOf(tareaSeleccionada);
            observableList.set(index, tareaSeleccionada);
            habilitarEdicion(false);
        }
    }

    /**
     * Maneja el evento de salir de la aplicación.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Salir".
     * Cierra la ventana de la aplicación.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnSalir(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.fireEvent(new WindowEvent(stage, WindowEvent.WINDOW_CLOSE_REQUEST));
    }

    /**
     * Maneja el evento de buscar tareas por título.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Buscar".
     * Filtra las tareas según el texto ingresado en el campo de búsqueda.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnBuscar(ActionEvent event) {
        String textoBuscado = txtBuscarTitulo.getText().toLowerCase();
        List<Tarea> todasTareas = tareasServicio.findAll();
        ObservableList<Tarea> tareasFiltradas = FXCollections.observableArrayList(
                todasTareas.stream()
                        .filter(tarea -> tarea.getTitulo().toLowerCase().contains(textoBuscado))
                        .toList()
        );
        lstVwListaDeTareas.setItems(tareasFiltradas);
    }

    /**
     * Maneja el evento de ordenar tareas por título.
     *
     * Este método se ejecuta cuando se hace clic en el botón "Ordenar por título".
     * Ordena las tareas alfabéticamente por su título.
     *
     * @param event El evento de acción que desencadenó este método
     */
    @FXML
    private void onActionBtnOrdenarPorTitulo(ActionEvent event) {
        FXCollections.sort(observableList, Comparator.comparing(Tarea::getTitulo));
    }

    /**
     * Filtra las tareas según su estado.
     *
     * Este método filtra las tareas según el estado seleccionado en el ComboBox
     * (Todas, Completadas, Pendientes) y actualiza la lista observable con las tareas filtradas.
     *
     * @param estado El estado por el cual filtrar las tareas
     */
    private void filtrarTareasPorEstado(String estado) {
        List<Tarea> todasTareas = tareasServicio.findAll();
        ObservableList<Tarea> tareasFiltradas = FXCollections.observableArrayList();

        switch (estado) {
            case "Completadas":
                tareasFiltradas.addAll(todasTareas.stream()
                        .filter(Tarea::getRealizada)
                        .toList());
                break;
            case "Pendientes":
                tareasFiltradas.addAll(todasTareas.stream()
                        .filter(tarea -> !tarea.getRealizada())
                        .toList());
                break;
            default:
                tareasFiltradas.addAll(todasTareas);
        }

        lstVwListaDeTareas.setItems(tareasFiltradas);
    }

    /**
     * Muestra los detalles de una tarea en los controles de edición.
     *
     * Este método se ejecuta cuando se selecciona una tarea en la lista.
     * Muestra los detalles de la tarea seleccionada en los controles de edición.
     *
     * @param tarea La tarea cuyos detalles se mostrarán
     */
    private void mostrarDetallesTarea(Tarea tarea) {
        if (tarea != null) {
            txtFldTitulo.setText(tarea.getTitulo());
            txtArDescripcion.setText(tarea.getDescription());
            chkBxRealizada.setSelected(tarea.getRealizada());
        } else {
            txtFldTitulo.clear();
            txtArDescripcion.clear();
            chkBxRealizada.setSelected(false);
        }
        habilitarEdicion(false);
    }

    /**
     * Habilita o deshabilita los controles de edición.
     *
     * Este método habilita o deshabilita los controles de edición según el valor del parámetro.
     * También gestiona el estado de los botones de acción.
     *
     * @param habilitar Indica si se deben habilitar (true) o deshabilitar (false) los controles de edición
     */
    private void habilitarEdicion(boolean habilitar) {
        txtFldTitulo.setDisable(!habilitar);
        txtArDescripcion.setDisable(!habilitar);
        chkBxRealizada.setDisable(!habilitar);
        btnGuardar.setDisable(!habilitar);
        btnNuevaTarea.setDisable(habilitar);
        btnModificar.setDisable(habilitar);
        btnEliminar.setDisable(habilitar);
    }

    /**
     * Muestra un diálogo de confirmación y devuelve el resultado.
     *
     * Este método muestra un diálogo de confirmación con el mensaje especificado
     * y devuelve true si el usuario confirma la acción, o false en caso contrario.
     *
     * @param mensaje El mensaje a mostrar en el diálogo de confirmación
     * @return true si el usuario confirma la acción, false en caso contrario
     */
    private boolean confirmarAccion(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar acción");
        alert.setHeaderText(mensaje);
        alert.setContentText("¿Estás seguro?");
        return alert.showAndWait()
                .filter(response -> response == ButtonType.OK)
                .isPresent();
    }
}