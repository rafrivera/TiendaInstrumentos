package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.database.DatabaseConnection;
import duoc.cl.tiendainstrumentos.exception.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.Marca;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseMarcaDao implements MarcaDao {

    @Override
    public List<Marca> cargar() throws PersistenciaException {
        List<Marca> listaMarcas = new ArrayList<>();
        String sql = "SELECT * FROM marca";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                listaMarcas.add(new Marca(
                        rs.getInt("id_marca"),
                        rs.getString("nombre_marca")
                ));
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Hubo un error al cargar las marcas.", e);
        }

        return listaMarcas;

    }

    @Override
    public Marca insertar(String nombreMarca) throws PersistenciaException {
        String sql = "INSERT INTO marca (nombre_marca) VALUES (?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nombreMarca);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se pudo registrar la marca");
            }



            // Crea un objeto de clase Marca con el ID generado automaticamente en MySQL
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int nuevoId = generatedKeys.getInt(1);

                    return new Marca(nuevoId, nombreMarca);
                } else {
                    throw new PersistenciaException("No se pudo obtener el ID de la marca");
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Hubo un error al insertar la marca", e);
        }
    }
}
