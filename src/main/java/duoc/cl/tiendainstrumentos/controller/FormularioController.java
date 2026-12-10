package duoc.cl.tiendainstrumentos.controller;

import duoc.cl.tiendainstrumentos.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class FormularioController {
    @FXML private ComboBox cmbTipo;

    @FXML private TextField txtCodigo;
    @FXML private ComboBox cmbMarca;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;

    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private ComboBox cmbEstado;

    @FXML private TextArea txtDescripcion;

    @FXML private Label lblMensajeTipo;

    // CUERDA
    @FXML private TextField txtCantidadCuerdas;
    @FXML private CheckBox chkElectrico;
    @FXML private ComboBox cmbTipoMadera;

    // VIENTO
    @FXML private ComboBox cmbMaterialCuerpo;
    @FXML private ComboBox cmbAfinacion;
    @FXML private CheckBox chkBoquilla;

    // PERCUSION
    @FXML private CheckBox chkAfinable;
    @FXML private ComboBox cmbMaterialParche;
    @FXML private CheckBox chkBaquetas;

    // PANELES PARA CADA TIPO DE INSTRUMENTO
    @FXML private GridPane gpnCuerda;
    @FXML private GridPane gpnViento;
    @FXML private GridPane gpnPercusion;

    // BOTÓN PARA EL TOGGLE
    @FXML private Button btnToggleMarca;

    // por defecto se selecciona una marca ya existente
    // por lo que creandoNuevaMarca queda en false
    private boolean creandoNuevaMarca = false;

    @FXML
    private void initialize() {
        // Manejo de los paneles según el tipo de instrumento
        cmbTipo.getItems().setAll("Cuerda", "Viento", "Percusión");

        mostrarPanel(null);

        cmbTipo.setOnAction((e) -> {
            String tipo = cmbTipo.getSelectionModel().getSelectedItem().toString();
            mostrarPanel(tipo);
        });

        // Muestra las diferentes opciones para cada ComboBox
        cmbEstado.getItems().setAll(
                EstadoInstrumento.DISPONIBLE.toString(),
                EstadoInstrumento.EN_MANTENCION.toString(),
                EstadoInstrumento.VENDIDO.toString()
        );
        cmbTipoMadera.getItems().setAll(
                TipoMadera.CAOBA.toString(),
                TipoMadera.ARCE.toString(),
                TipoMadera.ABETO.toString(),
                TipoMadera.PALO_ROSA.toString()
        );
        cmbMaterialCuerpo.getItems().setAll(
                MaterialCuerpo.MADERA.toString(),
                MaterialCuerpo.METAL.toString(),
                MaterialCuerpo.PLASTICO.toString(),
                MaterialCuerpo.PLATA.toString()
        );
        cmbAfinacion.getItems().setAll(
                Afinacion.DO.toString(),
                Afinacion.SI_BEMOL.toString(),
                Afinacion.MI_BEMOL.toString(),
                Afinacion.FA.toString()
        );
        cmbMaterialParche.getItems().setAll(
                MaterialParche.CUERO.toString(),
                MaterialParche.SINTETICO.toString(),
                MaterialParche.KEVLAR.toString()
        );

        // Manejo del toggle de la marca
        cmbMarca.managedProperty().bind(cmbMarca.visibleProperty());
        txtMarca.managedProperty().bind(txtMarca.visibleProperty());

        txtMarca.setVisible(false);

    }

    @FXML
    private void insertarInstrumento() {

    }

    private void mostrarPanel(String tipoSeleccionado) {

        lblMensajeTipo.setVisible(false);
        lblMensajeTipo.setManaged(false);

        gpnCuerda.setVisible(false);
        gpnCuerda.setManaged(false);

        gpnViento.setVisible(false);
        gpnViento.setManaged(false);

        gpnPercusion.setVisible(false);
        gpnPercusion.setManaged(false);

        if (tipoSeleccionado == null) {
            lblMensajeTipo.setVisible(true);
            lblMensajeTipo.setManaged(true);
        } else {
            switch (tipoSeleccionado) {
                case "Cuerda" -> {
                    gpnCuerda.setVisible(true);
                    gpnCuerda.setManaged(true);
                }
                case "Viento" -> {
                    gpnViento.setVisible(true);
                    gpnViento.setManaged(true);
                }
                case "Percusión" -> {
                    gpnPercusion.setVisible(true);
                    gpnPercusion.setManaged(true);
                }
            }
        }
    }

    @FXML
    private void toggleMarca() {
        // este es el toggle. invierte el valor booleano cada vez que se llama al metodo
        creandoNuevaMarca = !creandoNuevaMarca;

        if (creandoNuevaMarca) {

            cmbMarca.setVisible(false);

            txtMarca.setVisible(true);
            txtMarca.clear();
            btnToggleMarca.setText("×");

        } else {

            txtMarca.setVisible(false);
            cmbMarca.setVisible(true);
            btnToggleMarca.setText("+");

        }
    }
}
