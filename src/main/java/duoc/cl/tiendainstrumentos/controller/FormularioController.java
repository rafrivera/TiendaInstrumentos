package duoc.cl.tiendainstrumentos.controller;

import duoc.cl.tiendainstrumentos.exception.InstrumentoInvalidoException;
import duoc.cl.tiendainstrumentos.exception.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.*;
import duoc.cl.tiendainstrumentos.repository.InstrumentoRepository;
import duoc.cl.tiendainstrumentos.repository.MarcaRepository;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FormularioController {
    @FXML private ComboBox<String> cmbTipo;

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

    // Titulo del formulario
    // Cambia dependiendo si se va a insertar o editar un instrumento
    @FXML private Label lblTitulo;

    // por defecto se selecciona una marca ya existente
    // por lo que creandoNuevaMarca queda en false
    private boolean creandoNuevaMarca = false;

    // esto cambia solo si se ejecuta el metodo setInstrumentoAEditar
    // en el metodo para insertar/actualizar, si está null significa que estamos insertando un instrumento
    // lo que significa que debe ejecutar insertarInstrumento en el repsoitory
    private Instrumento instrumentoAEditar = null;

    @FXML
    private void initialize() {
        // Manejo de los paneles según el tipo de instrumento
        cmbTipo.getItems().setAll("Cuerda", "Viento", "Percusión");

        mostrarPanel(null);

        // Manejo del prefijo del codigo
        txtCodigo.setDisable(true);

        cmbTipo.setOnAction((e) -> {
            String tipo = cmbTipo.getSelectionModel().getSelectedItem();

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
    private void guardarInstrumento() throws InstrumentoInvalidoException {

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

                    if (instrumentoAEditar == null) {
                        InstrumentoRepository.insertarInstrumento(cuerda);
                    } else {
                        InstrumentoRepository.actualizarInstrumento(cuerda);
                    }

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

                    if (instrumentoAEditar == null) {
                        InstrumentoRepository.insertarInstrumento(viento);
                    } else {
                        InstrumentoRepository.actualizarInstrumento(viento);
                    }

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

                    if (instrumentoAEditar == null) {
                        InstrumentoRepository.insertarInstrumento(percusion);
                    } else {
                        InstrumentoRepository.actualizarInstrumento(percusion);
                    }

                }

                cerrarVentana();

            InstrumentoRepository.cargarInstrumentos();

        } catch (InstrumentoInvalidoException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    public void setInstrumentoAEditar(Instrumento i) {
        this.instrumentoAEditar = i;

        lblTitulo.setText("Editar Instrumento");

        cmbTipo.setDisable(true);

        txtCodigo.setTextFormatter(null);
        txtCodigo.setText(i.getCodigo());
        txtCodigo.setDisable(true);

        txtModelo.setText(i.getModelo());
        txtDescripcion.setText(i.getDescripcion());
        txtPrecio.setText( Double.toString(i.getPrecio()) );
        txtStock.setText( Integer.toString(i.getStock()) );
        cmbEstado.setValue(i.getEstado());

        for (Marca m : MarcaRepository.getMARCA()) {
            if (m.getIdMarca() == i.getMarca().getIdMarca()) {
                cmbMarca.setValue(m);
                break;
            }
        }

        if (i instanceof Cuerda) {

            Cuerda c = (Cuerda) i;

            cmbTipo.setValue("Cuerda");
            mostrarPanel("Cuerda");

            txtCantidadCuerdas.setText( Integer.toString(c.getCantidadCuerdas()) );
            chkElectrico.setSelected(c.isEsElectrico());
            cmbTipoMadera.setValue(c.getTipoMadera());

        } else if (i instanceof Percusion) {

            Percusion p = (Percusion) i;

            cmbTipo.setValue("Percusión");
            mostrarPanel("Percusión");

            chkAfinable.setSelected(p.isEsAfinable());
            cmbMaterialParche.setValue(p.getMaterialParche());
            chkBaquetas.setSelected(p.isIncluyeBaquetas());

        } else if (i instanceof Viento) {

            Viento v = (Viento) i;

            cmbTipo.setValue("Viento");
            mostrarPanel("Viento");

            cmbMaterialCuerpo.setValue(v.getMaterialCuerpo());
            cmbAfinacion.setValue(v.getAfinacion());
            chkBoquilla.setSelected(v.isIncluyeBoquilla());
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
            // Detecta varios espacios y los remplaza con solo un espacio
            String nombreNuevaMarca = txtMarca.getText().trim().replaceAll("\\s+", " ");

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

