package cl.duoc.eft.controller;

import cl.duoc.eft.dao.PersistenciaException;
import cl.duoc.eft.dao.VeterinarioDAOImpl;
import cl.duoc.eft.model.Veterinario;
import cl.duoc.eft.model.VeterinarioHonorarios;
import cl.duoc.eft.model.VeterinarioPlanta;
import cl.duoc.eft.repository.VeterinarioRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Controlador principal de la vista de veterinarios
public class MainController {

    private final VeterinarioRepository repo = new VeterinarioRepository(new VeterinarioDAOImpl());
    private final ObservableList<Veterinario> items = FXCollections.observableArrayList();
    private List<Veterinario> cache = new ArrayList<>();
    private static final Locale CL = Locale.forLanguageTag("es-CL");

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTarifa;
    @FXML private CheckBox chkBono;
    @FXML private TextField txtHoras;
    @FXML private TextField txtFiltro;

    @FXML private TableView<Veterinario> tabla;
    @FXML private TableColumn<Veterinario, Integer> colId;
    @FXML private TableColumn<Veterinario, String> colTipo;
    @FXML private TableColumn<Veterinario, String> colRut;
    @FXML private TableColumn<Veterinario, String> colNombre;
    @FXML private TableColumn<Veterinario, String> colCosto;

    @FXML private Label lblTotal;
    @FXML private Label lblEstado;

    private int idEdit = 0;

    // Configura las columnas de la tabla, el combo de tipos y el filtro en tiempo real
    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(VeterinarioPlanta.TIPO, VeterinarioHonorarios.TIPO));
        cbTipo.valueProperty().addListener((obs, oldV, newV) -> toggleCampos(newV));
        txtFiltro.textProperty().addListener((obs, oldV, newV) -> filtrarTabla(newV));

        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()).asObject());
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoContrato()));
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRut()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colCosto.setCellValueFactory(c -> new SimpleStringProperty(
                String.format(CL, "$%,.0f", c.getValue().calcularCosto())
        ));

        tabla.setItems(items);
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldS, sel) -> {
            if (sel != null) {
                llenarForm(sel);
            }
        });

        toggleCampos(null);
        cargar();
    }

    // Guarda un registro nuevo o actualiza el seleccionado
    @FXML
    private void onGuardar() {
        try {
            Veterinario v = leerForm();
            v.setId(idEdit);
            repo.guardar(v);
            limpiarForm();
            cargar();
            setMsg("Registro guardado ok.", false);
        } catch (IllegalArgumentException | PersistenciaException e) {
            setMsg(e.getMessage(), true);
        }
    }

    // Elimina el veterinario seleccionado en la tabla
    @FXML
    private void onEliminar() {
        Veterinario sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) {
            setMsg("Selecciona un registro de la tabla.", true);
            return;
        }
        try {
            repo.borrar(sel.getId());
            limpiarForm();
            cargar();
            setMsg("Registro eliminado.", false);
        } catch (PersistenciaException e) {
            setMsg(e.getMessage(), true);
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarForm();
        setMsg("Formulario limpio.", false);
    }

    // Abre la ventana secundaria con el resumen del registro seleccionado
    @FXML
    private void onDetalle() {
        Veterinario sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) {
            setMsg("Selecciona un registro para ver detalle.", true);
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/eft/view/detalle-view.fxml"));
            Stage st = new Stage();
            st.setTitle("Detalle");
            st.initModality(Modality.APPLICATION_MODAL);
            st.setScene(new Scene(loader.load()));
            DetalleController ctrl = loader.getController();
            ctrl.setVeterinario(sel);
            st.showAndWait();
        } catch (IOException e) {
            setMsg("Error al abrir detalle.", true);
        }
    }

    private void cargar() {
        try {
            cache = repo.listar();
            filtrarTabla(txtFiltro.getText());
        } catch (PersistenciaException e) {
            items.clear();
            actualizarSuma();
            setMsg("Error BD: " + e.getMessage(), true);
        }
    }

    private void filtrarTabla(String texto) {
        items.setAll(repo.buscar(cache, texto));
        actualizarSuma();
    }

    private void actualizarSuma() {
        double suma = repo.total(items);
        lblTotal.setText(String.format(CL, "Total: $%,.0f", suma));
    }

    // Valida los datos ingresados y crea el objeto segun el tipo de contrato
    private Veterinario leerForm() {
        String tipo = cbTipo.getValue();
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Selecciona tipo de contrato.");
        }

        String rut = txtRut.getText() == null ? "" : txtRut.getText().trim();
        if (rut.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el RUT.");
        }

        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el nombre.");
        }

        String tarifaTxt = txtTarifa.getText() == null ? "" : txtTarifa.getText().trim();
        if (tarifaTxt.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar la tarifa.");
        }

        double tarifa;
        try {
            tarifa = Double.parseDouble(tarifaTxt);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Tarifa invalida.");
        }

        if (VeterinarioPlanta.TIPO.equals(tipo)) {
            return new VeterinarioPlanta(rut, nombre, tarifa, chkBono.isSelected());
        }

        String horasTxt = txtHoras.getText() == null ? "" : txtHoras.getText().trim();
        if (horasTxt.isBlank()) {
            throw new IllegalArgumentException("Faltan las horas de operativo.");
        }

        int hrs;
        try {
            hrs = Integer.parseInt(horasTxt);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Horas invalidas.");
        }
        return new VeterinarioHonorarios(rut, nombre, tarifa, hrs);
    }

    private void llenarForm(Veterinario v) {
        idEdit = v.getId();
        cbTipo.setValue(v.getTipoContrato());
        txtRut.setText(v.getRut());
        txtNombre.setText(v.getNombre());
        txtTarifa.setText(String.valueOf(v.getTarifaBase()));
        if (v instanceof VeterinarioPlanta p) {
            chkBono.setSelected(p.isBonoUrgencia());
            txtHoras.clear();
        } else if (v instanceof VeterinarioHonorarios h) {
            txtHoras.setText(String.valueOf(h.getHorasOperativo()));
            chkBono.setSelected(false);
        }
    }

    // Habilita o deshabilita bono u horas segun el tipo elegido
    private void toggleCampos(String tipo) {
        boolean esP = VeterinarioPlanta.TIPO.equals(tipo);
        boolean esH = VeterinarioHonorarios.TIPO.equals(tipo);
        chkBono.setDisable(!esP);
        txtHoras.setDisable(!esH);
    }

    private void limpiarForm() {
        idEdit = 0;
        cbTipo.setValue(null);
        txtRut.clear();
        txtNombre.clear();
        txtTarifa.clear();
        chkBono.setSelected(false);
        txtHoras.clear();
        tabla.getSelectionModel().clearSelection();
        toggleCampos(null);
    }

    private void setMsg(String m, boolean err) {
        lblEstado.setText(m);
        if (err) {
            lblEstado.setStyle("-fx-text-fill: #8a1f1f;");
        } else {
            lblEstado.setStyle("-fx-text-fill: #1e4620;");
        }
    }
}

