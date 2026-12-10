package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.model.Marca;

import java.util.List;

public interface MarcaDao {
    // para esta interfaz solo será necesario insertar y cargar
    Marca insertar(String nombreMarca); // Create
    List<Marca> cargar();               // Read
}
