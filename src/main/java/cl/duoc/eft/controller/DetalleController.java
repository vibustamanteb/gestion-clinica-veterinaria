package cl.duoc.eft.controller;

import cl.duoc.eft.model.Veterinario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.util.Locale;

// Controlador de la ventana secundaria que muestra el detalle del veterinario
public class DetalleController {

    private static final Locale CL = Locale.forLanguageTag("es-CL");

    @FXML private Label lblInfo;
    @FXML private Label lblMonto;

    // Carga los datos y el costo total del veterinario seleccionado
    public void setVeterinario(Veterinario v) {
        if (v != null) {
            lblInfo.setText(v.resumen());
            lblMonto.setText(String.format(CL, "Costo: $%,.0f", v.calcularCosto()));
        } else {
            lblInfo.setText("Sin informacion disponible.");
            lblMonto.setText("Costo: $0");
        }
    }

    // Cierra la ventana modal
    @FXML
    private void onCerrar() {
        if (lblInfo != null && lblInfo.getScene() != null) {
            Stage s = (Stage) lblInfo.getScene().getWindow();
            s.close();
        }
    }
}
