package cl.duoc.eft.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Clase principal de JavaFX que carga la vista inicial
public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Carga la interfaz principal desde el archivo FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/eft/view/principal-view.fxml"));
        Scene scene = new Scene(loader.load(), 840, 480);
        stage.setTitle("Clinica Veterinaria - EFT");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
