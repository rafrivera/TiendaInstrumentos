package duoc.cl.tiendainstrumentos.repository;

import duoc.cl.tiendainstrumentos.dao.DatabaseInstrumentoDao;
import duoc.cl.tiendainstrumentos.dao.InstrumentoDao;
import duoc.cl.tiendainstrumentos.exception.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.Instrumento;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public final class InstrumentoRepository {
    private static final InstrumentoDao DAO = new DatabaseInstrumentoDao();
    private static final ObservableList<Instrumento> INSTRUMENTOS = FXCollections.observableArrayList();

    public InstrumentoRepository() {
    }

    public static ObservableList<Instrumento> getINSTRUMENTOS() {
        return INSTRUMENTOS;
    }

    public static void cargarInstrumentos() throws PersistenciaException {
        INSTRUMENTOS.setAll(DAO.cargar());
    }

    public static void insertarInstrumento(Instrumento i) throws PersistenciaException {
        DAO.insertar(i);
    }

    public static void actualizarInstrumento(Instrumento i) throws PersistenciaException {
        DAO.actualizar(i);
    }

    public static void eliminarInstrumento(Instrumento i) throws PersistenciaException {
        DAO.eliminar(i);
    }
}
