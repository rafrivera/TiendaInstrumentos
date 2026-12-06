package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.model.Instrumento;

import java.util.List;

public interface InstrumentoDao {
    void insertar(Instrumento i);   // Create
    List<Instrumento> cargar();     // Read
    void actualizar(Instrumento i); // Update
    void eliminar(Instrumento i);   // Delete
}
