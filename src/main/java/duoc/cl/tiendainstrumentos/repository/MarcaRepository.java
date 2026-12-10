package duoc.cl.tiendainstrumentos.repository;

import duoc.cl.tiendainstrumentos.dao.DatabaseMarcaDao;
import duoc.cl.tiendainstrumentos.dao.MarcaDao;
import duoc.cl.tiendainstrumentos.model.Instrumento;
import duoc.cl.tiendainstrumentos.model.Marca;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MarcaRepository {
    private static final MarcaDao DAO = new DatabaseMarcaDao();
    private static final ObservableList<Marca> MARCAS = FXCollections.observableArrayList();

    public MarcaRepository() {
    }

    public static ObservableList<Marca> getMARCA() {
        return MARCAS;
    }

    public static void cargarMarcas() {
        MARCAS.setAll(DAO.cargar());
    }

    public static void insertarMarca(String nombreMarca) {
        DAO.insertar(nombreMarca);
    }
}
