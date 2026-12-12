package cl.duoc.eft.controller;

import cl.duoc.eft.model.Veterinario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DetalleController {

    @FXML private Label lblInfo;
    @FXML private Label lblMonto;

    public void setVeterinario(Veterinario v) {
        if (v != null) {
            lblInfo.setText(v.resumen());
            lblMonto.setText(String.format("Costo: $%,.0f", v.calcularCosto()));
        }
    }

    @FXML
    private void onCerrar() {
        Stage s = (Stage) lblInfo.getScene().getWindow();
        s.close();
    }
}
