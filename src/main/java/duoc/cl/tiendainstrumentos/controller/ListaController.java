package duoc.cl.tiendainstrumentos.controller;

import duoc.cl.tiendainstrumentos.model.Instrumento;
import duoc.cl.tiendainstrumentos.repository.InstrumentoRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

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


        repo.cargarInstrumentos();
        tblInstrumentos.setItems(repo.getINSTRUMENTOS());
    }

    /*
    * este metodo abre una nueva ventana con formulario-view.fxml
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
        }
    }
}
