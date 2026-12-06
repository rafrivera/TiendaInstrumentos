package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.database.DatabaseConection;
import duoc.cl.tiendainstrumentos.model.Instrumento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseInstrumentoDao implements InstrumentoDao {
    public List<Instrumento> cargar() throws PersistenciaException {
        List<Instrumento> listaInstrumentos = new ArrayList<>();
        String sql = "SELECT * FROM instrumento";

        try (Connection con = DatabaseConection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new PersistenciaException("Hubo un error al cargar los datos. Revise la conexión.", e);
        }
    }
}
