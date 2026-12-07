package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.database.DatabaseConection;
import duoc.cl.tiendainstrumentos.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseInstrumentoDao implements InstrumentoDao {
    public List<Instrumento> cargar() throws PersistenciaException {
        List<Instrumento> listaInstrumentos = new ArrayList<>();
        String sql = "SELECT i.codigo, i.descripcion, i.modelo, i.precio, i.stock, i.fk_id_estado,\n" +
                "\t\tm.id_marca, m.nombre_marca,\n" +
                "\t\tv.fk_codigo AS cod_cuerda, v.fk_id_material_cuerpo, v.fk_id_afinacion, v.incluye_boquilla,\n" +
                "\t\tp.fk_codigo AS cod_percusion, p.es_afinable, p.fk_id_material_parche, p.incluye_baquetas,\n" +
                "\t\tc.fk_codigo AS cod_cuerda, c.cantidad_cuerdas, c.es_electrico, c.fk_id_tipo_madera\n" +
                "FROM instrumento i\n" +
                "JOIN marca m ON i.fk_id_marca = m.id_marca\n" +
                "LEFT JOIN viento v ON i.codigo = v.fk_codigo\n" +
                "LEFT JOIN percusion p ON i.codigo = p.fk_codigo\n" +
                "LEFT JOIN cuerda c ON i.codigo = c.fk_codigo\n" +
                "ORDER BY i.codigo;";

        try (Connection con = DatabaseConection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String codigo = rs.getString("codigo");
                String descripcion = rs.getString("descripcion");
                Marca marca = new Marca(
                        rs.getInt("id_marca"),
                        rs.getString("nombre_marca")
                );
                String modelo = rs.getString("modelo");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                EstadoInstrumento estado = EstadoInstrumento.fromId(rs.getInt("fk_id_estado"));

                /*

                * Lo que hace el metodo fromId de los enum es recibir un id y convertirlo a la constante que se requiere
                * ej: EstadoInstrumento.fromId(2) -> EstadoInstrumento.EN_MANTENCION = "En mantención"

                */

                if (rs.getString("cod_cuerda") != null) {

                    int cantidadCuerdas = rs.getInt("cantidad_cuerdas");
                    boolean esElectrico = rs.getBoolean("es_electrico");
                    TipoMadera tipoMadera = TipoMadera.fromId(rs.getInt("fk_id_tipo_madera"));

                    listaInstrumentos.add(new Cuerda(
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
                    ));

                } else if (rs.getString("cod_percusion") != null) {

                    boolean esAfinable = rs.getBoolean("es_afinable");
                    MaterialParche materialParche = MaterialParche.fromId(rs.getInt("fk_material_parche"));
                    boolean incluyeBaquetas = rs.getBoolean("incluye_baquetas");

                    listaInstrumentos.add(new Percusion(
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
                    ));

                } else if (rs.getString("cod_viento") != null) {

                    MaterialCuerpo materialCuerpo = MaterialCuerpo.fromId(rs.getInt("fk_material_cuerpo"));
                    Afinacion afinacion = Afinacion.fromId(rs.getInt("fk_afinacion"));
                    boolean incluyeBoquilla = rs.getBoolean("incluye_boquilla");

                    listaInstrumentos.add(new Viento(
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
                    ));

                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new PersistenciaException("Hubo un error al cargar los datos. Revise la conexión.", e);
        }
    }
}
