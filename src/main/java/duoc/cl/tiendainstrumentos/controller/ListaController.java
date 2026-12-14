package duoc.cl.tiendainstrumentos.controller;

import duoc.cl.tiendainstrumentos.exception.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.Instrumento;
import duoc.cl.tiendainstrumentos.repository.InstrumentoRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class ListaController {
    @FXML private TableView<Instrumento> tblInstrumentos;

    @FXML private TableColumn<Instrumento, String> colCodigo;
    @FXML private TableColumn<Instrumento, String> colDescripcion;
    @FXML private TableColumn<Instrumento, String> colMarca;
    @FXML private TableColumn<Instrumento, String> colModelo;
    @FXML private TableColumn<Instrumento, Double> colPrecio;
    @FXML private TableColumn<Instrumento, Integer> colStock;
    @FXML private TableColumn<Instrumento, String> colEstado;
    @FXML private TableColumn<Instrumento, Double> colCostoMantencion;

    // Botones para desabilitar en caso de estar sin conexión a la base de datos
    @FXML private Button btnInsertar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    InstrumentoRepository repo = new InstrumentoRepository();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colMarca.setCellValueFactory(cellData -> {
            Instrumento instrumento = cellData.getValue();
            String nombreMarca = instrumento.getMarca().getNombreMarca();

            return new SimpleStringProperty(nombreMarca);
        });
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(cellData -> {
            Instrumento instrumento = cellData.getValue();
            String nombreEstado = instrumento.getEstado().toString();

            return new SimpleStringProperty(nombreEstado);
        });
        colCostoMantencion.setCellValueFactory(cellData -> {
            Instrumento instrumento = cellData.getValue();
            double costoMantencion = instrumento.calcularCostoMantencion();

            return new SimpleDoubleProperty(costoMantencion).asObject();
        });


        try {
            repo.cargarInstrumentos();
            tblInstrumentos.setItems(repo.getINSTRUMENTOS());
        } catch (PersistenciaException e) {
            mostrarError("Revise la conexión a la base de datos. ");

            tblInstrumentos.setPlaceholder(new Label("Sin conexión"));

            btnInsertar.setDisable(true);
            btnEditar.setDisable(true);
            btnEliminar.setDisable(true);

        }
    }

    /*
    * el siguiente metodo abre una nueva ventana con formulario-view.fxml
    * el cual sirve para crear un producto
     */
    @FXML
    private void insertarInstrumento(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/duoc/cl/tiendainstrumentos/view/formulario-view.fxml"));
            Parent root = loader.load();

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle("Insertar instrumento");
            nuevaVentana.setScene(new Scene(root));

            nuevaVentana.initModality(Modality.APPLICATION_MODAL);

            nuevaVentana.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir el formulario. " + e.getMessage());
        }
    }

    @FXML
    private void editarInstrumento() {
        Instrumento seleccionado = tblInstrumentos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona un instrumento para editar");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/duoc/cl/tiendainstrumentos/view/formulario-view.fxml"));
            Parent root = loader.load();

            // carga el isntrumento antes de abrir la ventana
            FormularioController controller = loader.getController();
            controller.setInstrumentoAEditar(seleccionado);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle("Editar instrumento");
            nuevaVentana.setScene(new Scene(root));

            nuevaVentana.initModality(Modality.APPLICATION_MODAL);

            nuevaVentana.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir el formulario. " + e.getMessage());
        }
    }

    @FXML
    private void eliminarInstrumento() throws PersistenciaException {
        Instrumento seleccionado = tblInstrumentos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona un instrumento para eliminar.");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación");
        alerta.setHeaderText("¿Deseas eliminar el instrumento " + seleccionado.getCodigo() + "?");
        alerta.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> resultado = alerta.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            InstrumentoRepository.eliminarInstrumento(seleccionado);
            InstrumentoRepository.cargarInstrumentos();
        }

    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Ocurrió un error.");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
