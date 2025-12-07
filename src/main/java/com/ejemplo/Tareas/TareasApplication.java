/**
 * Clase TareasApplication
 *
 * Esta clase es la clase principal de la aplicación de gestión de tareas.
 * Extiende la clase Application de JavaFX para integrar una aplicación Spring Boot
 * con una interfaz gráfica de usuario JavaFX.
 *
 * @author Juan Azahid Tapia Vigil
 * @version 1.0
 * @since 2025-12-06
 */
package com.ejemplo.Tareas;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import net.rgielen.fxweaver.core.FxWeaver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Clase principal de la aplicación que integra Spring Boot con JavaFX.
 *
 * Esta clase extiende {@link Application} de JavaFX y utiliza Spring Boot para
 * gestionar las dependencias y el contexto de la aplicación. Utiliza FxWeaver
 * para cargar la vista FXML y su controlador asociado.
 *
 * El ciclo de vida de la aplicación sigue el patrón de JavaFX, con métodos
 * como {@code init()}, {@code start()} y {@code stop()} para gestionar el inicio,
 * ejecución y finalización de la aplicación.
 */
@SpringBootApplication(scanBasePackages = "com.ejemplo")
public class TareasApplication extends Application {

    /**
     * Contexto de la aplicación Spring Boot.
     *
     * Este campo almacena el contexto de la aplicación Spring Boot, que se utiliza
     * para obtener beans y gestionar el ciclo de vida de la aplicación.
     */
    private ConfigurableApplicationContext applicationContext;

    /**
     * Método principal de la aplicación.
     *
     * Este método es el punto de entrada de la aplicación. Llama al método
     * {@code launch} de JavaFX para iniciar la aplicación gráfica.
     *
     * @param args Argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Método de inicialización de la aplicación.
     *
     * Este método se ejecuta antes de que se muestre la interfaz gráfica.
     * Se utiliza para inicializar el contexto de Spring Boot.
     */
    @Override
    public void init() {
        applicationContext = SpringApplication.run(TareasApplication.class);
    }

    /**
     * Método de inicio de la aplicación.
     *
     * Este método se ejecuta cuando la aplicación está lista para mostrar
     * su interfaz gráfica. Se utiliza para cargar la vista principal y mostrarla
     * en el escenario (Stage) de JavaFX.
     *
     * @param stage El escenario principal de la aplicación
     */
    @Override
    public void start(Stage stage) {
        // Obtener el bean FxWeaver del contexto de Spring
        FxWeaver fxWeaver = applicationContext.getBean(FxWeaver.class);

        // Cargar la vista principal y su controlador
        Parent root = fxWeaver.loadView(TareasControlador.class);

        // Configurar la escena principal
        Scene scene = new Scene(root, 800, 600);

        // Configurar el escenario principal
        stage.setTitle("Gestor de Tareas");
        stage.setScene(scene);

        // Mostrar el escenario
        stage.show();
    }

    /**
     * Método de finalización de la aplicación.
     *
     * Este método se ejecuta cuando la aplicación se cierra. Se utiliza
     * para cerrar el contexto de Spring Boot y liberar recursos.
     */
    @Override
    public void stop() {
        applicationContext.close();
    }
}