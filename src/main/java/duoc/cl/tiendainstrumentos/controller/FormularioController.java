package duoc.cl.tiendainstrumentos.controller;

import duoc.cl.tiendainstrumentos.dao.InstrumentoInvalidoException;
import duoc.cl.tiendainstrumentos.dao.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.*;
import duoc.cl.tiendainstrumentos.repository.InstrumentoRepository;
import duoc.cl.tiendainstrumentos.repository.MarcaRepository;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FormularioController {
    @FXML private ComboBox cmbTipo;

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Marca> cmbMarca;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;

    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private ComboBox<EstadoInstrumento> cmbEstado;

    @FXML private TextArea txtDescripcion;

    @FXML private Label lblMensajeTipo;

    // CUERDA
    @FXML private TextField txtCantidadCuerdas;
    @FXML private CheckBox chkElectrico;
    @FXML private ComboBox<TipoMadera> cmbTipoMadera;

    // VIENTO
    @FXML private ComboBox<MaterialCuerpo> cmbMaterialCuerpo;
    @FXML private ComboBox<Afinacion> cmbAfinacion;
    @FXML private CheckBox chkBoquilla;

    // PERCUSION
    @FXML private CheckBox chkAfinable;
    @FXML private ComboBox<MaterialParche> cmbMaterialParche;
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

        // Manejo del prefijo del codigo
        txtCodigo.setDisable(true);

        cmbTipo.setOnAction((e) -> {
            String tipo = cmbTipo.getSelectionModel().getSelectedItem().toString();

            // Mostrar el panel según el tipo de instrumento
            mostrarPanel(tipo);

            // Cambiar el prefijo según el tipo
            if (tipo.isEmpty()) {
                txtCodigo.setDisable(true);
                txtCodigo.clear();
            } else {
                txtCodigo.setDisable(false);
                switch (tipo) {
                    case "Cuerda" -> configurarPrefijoCodigo("C-");
                    case "Viento" -> configurarPrefijoCodigo("V-");
                    case "Percusión" -> configurarPrefijoCodigo("P-");
                }
            }
        });

        // Muestra las diferentes opciones para cada ComboBox
        cmbEstado.getItems().setAll(
                EstadoInstrumento.values()
        );
        cmbTipoMadera.getItems().setAll(
                TipoMadera.values()
        );
        cmbMaterialCuerpo.getItems().setAll(
                MaterialCuerpo.values()
        );
        cmbAfinacion.getItems().setAll(
                Afinacion.values()
        );
        cmbMaterialParche.getItems().setAll(
                MaterialParche.values()
        );



        // Manejo del toggle de la marca
        cmbMarca.managedProperty().bind(cmbMarca.visibleProperty());
        txtMarca.managedProperty().bind(txtMarca.visibleProperty());

        txtMarca.setVisible(false);

        cargarMarcas();

    }

    @FXML
    private void insertarInstrumento() throws InstrumentoInvalidoException {

        try {
            String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim();
            Marca marca = obtenerMarcaSeleccionada();
            String modelo = txtModelo.getText() == null ? "" : txtModelo.getText().trim();
            String precioTexto = txtPrecio.getText() == null ? "" : txtPrecio.getText().trim();
            String stockTexto = txtStock.getText() == null ? "" : txtStock.getText().trim();
            EstadoInstrumento estado = cmbEstado.getValue();

            String descripcion = txtDescripcion.getText() == null ? "" : txtDescripcion.getText().trim();

            if (codigo.length() != 6) {
                txtCodigo.requestFocus();
                throw new InstrumentoInvalidoException("El codigo debe tener el siguiente formato: X-XXXX");
            }


            if (modelo.isEmpty()) {
                txtModelo.requestFocus();
                throw new InstrumentoInvalidoException("El modelo no puede estar vacio");
            }

            double precio;
            try {
                precio = Double.parseDouble(precioTexto);
            } catch (NumberFormatException e) {
                throw new InstrumentoInvalidoException("El precio debe ser numerico. " + e.getMessage());
            }
            if (precio <= 0) {
                txtPrecio.requestFocus();
                throw new InstrumentoInvalidoException("El precio debe ser mayor a 0");
            }

            int stock;
            try {
                stock = Integer.parseInt(stockTexto);
            } catch (NumberFormatException e) {
                txtStock.requestFocus();
                throw new InstrumentoInvalidoException("La cantidad de stock debe ser numerica. " + e.getMessage());
            }
            if (stock < 0) {
                txtStock.requestFocus();
                throw new InstrumentoInvalidoException("La cantidad de stock debe ser mayor o igual 0");
            }

            if (estado == null) {
                cmbEstado.requestFocus();
                throw new InstrumentoInvalidoException("Selecciona un estado");
            }

            if (descripcion.isEmpty()) {
                txtDescripcion.requestFocus();
                throw new InstrumentoInvalidoException("La descripcion no puede estar vacia");
            }

            if (cmbTipo.getValue().equals("Cuerda")) {
                String cantidadCuerdasTexto = txtCantidadCuerdas.getText() == null ? "" : txtCantidadCuerdas.getText().trim();
                boolean esElectrico = chkElectrico.isSelected();
                TipoMadera tipoMadera = cmbTipoMadera.getValue();

                int cantidadCuerdas;
                try {
                    cantidadCuerdas = Integer.parseInt(cantidadCuerdasTexto);
                } catch (NumberFormatException e) {
                    txtCantidadCuerdas.requestFocus();
                    throw new InstrumentoInvalidoException("La cantidad de cuerdas debe ser numerica. " + e.getMessage());
                }

                if (tipoMadera == null) {
                    cmbTipoMadera.requestFocus();
                    throw new InstrumentoInvalidoException("Selecciona un tipo de madera");
                }

                Cuerda cuerda = new Cuerda(
                        codigo,
                        descripcion,
                        marca,
                        modelo,
                        precio,
                        stock,
                        estado,
                        cantidadCuerdas,
                        esElectrico,
                        tipoMadera
                );

                InstrumentoRepository.insertarInstrumento(cuerda);
                InstrumentoRepository.cargarInstrumentos();


            } else if (cmbTipo.getValue().equals("Viento")) {
                MaterialCuerpo materialCuerpo = cmbMaterialCuerpo.getValue();
                Afinacion afinacion = cmbAfinacion.getValue();
                boolean incluyeBoquilla = chkBoquilla.isSelected();

                if (materialCuerpo == null) {
                    cmbMaterialCuerpo.requestFocus();
                    throw new InstrumentoInvalidoException("Selecciona un material del cuerpo");
                }

                if (afinacion == null) {
                    cmbAfinacion.requestFocus();
                    throw new InstrumentoInvalidoException("Selecciona una afinación");
                }

                Viento viento = new Viento(
                        codigo,
                        descripcion,
                        marca,
                        modelo,
                        precio,
                        stock,
                        estado,
                        materialCuerpo,
                        afinacion,
                        incluyeBoquilla
                );

                InstrumentoRepository.insertarInstrumento(viento);
                InstrumentoRepository.cargarInstrumentos();

            } else if (cmbTipo.getValue().equals("Percusión")) {
                boolean esAfinable = chkAfinable.isSelected();
                MaterialParche materialParche = cmbMaterialParche.getValue();
                boolean incluyeBaquetas = chkBaquetas.isSelected();

                if (materialParche == null) {
                    cmbMaterialParche.requestFocus();
                    throw new InstrumentoInvalidoException("Selecciona un material del parche");
                }

                Percusion percusion = new Percusion(
                        codigo,
                        descripcion,
                        marca,
                        modelo,
                        precio,
                        stock,
                        estado,
                        esAfinable,
                        materialParche,
                        incluyeBaquetas
                );

                InstrumentoRepository.insertarInstrumento(percusion);
                InstrumentoRepository.cargarInstrumentos();

            }

            cerrarVentana();

        } catch (InstrumentoInvalidoException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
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

    private void cargarMarcas() {
        try {
            MarcaRepository.cargarMarcas();
            ObservableList<Marca> listaMarcas = MarcaRepository.getMARCA();

            cmbMarca.setItems(listaMarcas);
        } catch (PersistenciaException e) {
            mostrarError("Hubo un error al cargar las marcas. " + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Valor inválido");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private Marca obtenerMarcaSeleccionada() throws PersistenciaException {
        if (!creandoNuevaMarca) {
            Marca seleccionada = cmbMarca.getValue();

            if (seleccionada == null) {
                cmbMarca.requestFocus();
                throw new InstrumentoInvalidoException("Selecciona una marca");
            }

            return seleccionada;
        } else {
            String nombreNuevaMarca = txtMarca.getText() == null ? "" : txtMarca.getText().trim();

            if (nombreNuevaMarca.isEmpty()) {
                throw new InstrumentoInvalidoException("La marca no puede estar vacia");
            }

            // revisa que la marca no esté en la lista de marcas
            for (Marca m : MarcaRepository.getMARCA()) {
                if (m.getNombreMarca().equalsIgnoreCase(nombreNuevaMarca)) {
                    return m;
                }
            }

            return MarcaRepository.insertarMarca(nombreNuevaMarca);
        }
    }

    // metodo para agregar el prefijo automaticamente
    private void configurarPrefijoCodigo(String prefijo) {
        txtCodigo.setTextFormatter(null); // importante para que no use el text formatter del tipo seleccionado anterior
        txtCodigo.clear();
        txtCodigo.setText(prefijo);

        TextFormatter<String> formatter = new TextFormatter<>(change -> {
            String nuevoTexto = change.getControlNewText();

            if (!nuevoTexto.startsWith(prefijo)) {
                return null;
            }

            return change;
        });

        txtCodigo.setTextFormatter(formatter);

        txtCodigo.positionCaret(prefijo.length());
    }
}

