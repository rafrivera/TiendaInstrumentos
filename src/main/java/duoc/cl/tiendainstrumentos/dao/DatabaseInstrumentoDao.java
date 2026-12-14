package duoc.cl.tiendainstrumentos.dao;

import duoc.cl.tiendainstrumentos.database.DatabaseConnection;
import duoc.cl.tiendainstrumentos.exception.PersistenciaException;
import duoc.cl.tiendainstrumentos.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseInstrumentoDao implements InstrumentoDao {

    @Override
    public List<Instrumento> cargar() throws PersistenciaException {
        List<Instrumento> listaInstrumentos = new ArrayList<>();
        String sql = "SELECT i.codigo, i.descripcion, i.modelo, i.precio, i.stock, i.fk_id_estado,\n" +
                "\t\tm.id_marca, m.nombre_marca,\n" +
                "\t\tv.fk_codigo AS cod_viento, v.fk_id_material_cuerpo, v.fk_id_afinacion, v.incluye_boquilla,\n" +
                "\t\tp.fk_codigo AS cod_percusion, p.es_afinable, p.fk_id_material_parche, p.incluye_baquetas,\n" +
                "\t\tc.fk_codigo AS cod_cuerda, c.cantidad_cuerdas, c.es_electrico, c.fk_id_tipo_madera\n" +
                "FROM instrumento i\n" +
                "JOIN marca m ON i.fk_id_marca = m.id_marca\n" +
                "LEFT JOIN viento v ON i.codigo = v.fk_codigo\n" +
                "LEFT JOIN percusion p ON i.codigo = p.fk_codigo\n" +
                "LEFT JOIN cuerda c ON i.codigo = c.fk_codigo\n" +
                "ORDER BY i.codigo;";

        try (Connection con = DatabaseConnection.getConnection();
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
                    MaterialParche materialParche = MaterialParche.fromId(rs.getInt("fk_id_material_parche"));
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

                    MaterialCuerpo materialCuerpo = MaterialCuerpo.fromId(rs.getInt("fk_id_material_cuerpo"));
                    Afinacion afinacion = Afinacion.fromId(rs.getInt("fk_id_afinacion"));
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

        return listaInstrumentos;
    }

    @Override
    public void insertar(Instrumento i) throws PersistenciaException {

        String sqlInstrumento = "INSERT INTO instrumento (codigo, descripcion, fk_id_marca, modelo, precio, stock, fk_id_estado) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement psInstrumento = con.prepareStatement(sqlInstrumento)) {

            psInstrumento.setString(1, i.getCodigo());
            psInstrumento.setString(2, i.getDescripcion());
            psInstrumento.setInt(3, i.getMarca().getIdMarca());
            psInstrumento.setString(4, i.getModelo());
            psInstrumento.setDouble(5, i.getPrecio());
            psInstrumento.setInt(6, i.getStock());
            psInstrumento.setInt(7, i.getEstado().getIdEstado());

            int filasInstrumento = psInstrumento.executeUpdate();
            if (filasInstrumento == 0) {
                throw new PersistenciaException("No se pudo registrar el instrumento base");
            }

            if (i instanceof Cuerda) {
                Cuerda c = (Cuerda) i;

                String sqlCuerda = "INSERT INTO cuerda (fk_codigo, cantidad_cuerdas, es_electrico, fk_id_tipo_madera) VALUES (?, ?, ?, ?)";

                try (PreparedStatement psCuerda = con.prepareStatement(sqlCuerda)) {

                    psCuerda.setString(1, c.getCodigo());
                    psCuerda.setInt(2, c.getCantidadCuerdas());
                    psCuerda.setBoolean(3, c.isEsElectrico());
                    psCuerda.setInt(4, c.getTipoMadera().getIdTipoMadera());

                    int filasCuerda = psCuerda.executeUpdate();
                    if (filasCuerda == 0) {
                        throw new PersistenciaException("No se pudo registrar el instrumento de cuerda");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al insertar el instrumento de cuerda", e);
                }

            } else if (i instanceof Percusion) {
                Percusion p = (Percusion) i;

                String sqlPercusion = "INSERT INTO percusion (fk_codigo, es_afinable, fk_id_material_parche, incluye_baquetas) VALUES (?, ?, ?, ?)";

                try (PreparedStatement psPercusion = con.prepareStatement(sqlPercusion)) {

                    psPercusion.setString(1, p.getCodigo());
                    psPercusion.setBoolean(2, p.isEsAfinable());
                    psPercusion.setInt(3, p.getMaterialParche().getIdMaterialParche());
                    psPercusion.setBoolean(4, p.isIncluyeBaquetas());

                    int filasPercusion = psPercusion.executeUpdate();
                    if (filasPercusion == 0) {
                        throw new PersistenciaException("No se pudo registrar el instrumento de percusion");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al insertar el instrumento de percusion", e);
                }

            } else if (i instanceof Viento) {
                Viento v = (Viento) i;

                String sqlViento = "INSERT INTO viento (fk_codigo, fk_id_material_cuerpo, fk_id_afinacion, incluye_boquilla) VALUES (?, ?, ?, ?)";

                try (PreparedStatement psViento = con.prepareStatement(sqlViento)) {

                    psViento.setString(1, v.getCodigo());
                    psViento.setInt(2, v.getMaterialCuerpo().getIdMaterialCuerpo());
                    psViento.setInt(3, v.getAfinacion().getIdAfinacion());
                    psViento.setBoolean(4, v.isIncluyeBoquilla());

                    int filasViento = psViento.executeUpdate();
                    if (filasViento == 0) {
                        throw new PersistenciaException("No se pudo registrar el instrumento de viento");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al insertar el instrumento de viento", e);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Hubo un error al insertar el instrumento.", e);
        }

    }

    @Override
    public void actualizar(Instrumento i) throws PersistenciaException{
        String sqlInstrumento = "UPDATE instrumento SET descripcion = ?, fk_id_marca = ?, modelo = ?, precio = ?, stock = ?, fk_id_estado = ? WHERE codigo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement psInstrumento = con.prepareStatement(sqlInstrumento)) {

            psInstrumento.setString(1, i.getDescripcion());
            psInstrumento.setInt(2, i.getMarca().getIdMarca());
            psInstrumento.setString(3, i.getModelo());
            psInstrumento.setDouble(4, i.getPrecio());
            psInstrumento.setInt(5, i.getStock());
            psInstrumento.setInt(6, i.getEstado().getIdEstado());

            psInstrumento.setString(7, i.getCodigo());

            int filasInstrumento = psInstrumento.executeUpdate();
            if (filasInstrumento == 0) {
                throw new PersistenciaException("No se pudo actualizar el instrumento base");
            }

            if (i instanceof Cuerda) {
                Cuerda c = (Cuerda) i;

                String sqlCuerda = "UPDATE cuerda SET cantidad_cuerdas = ?, es_electrico = ?, fk_id_tipo_madera = ? WHERE fk_codigo = ?";

                try (PreparedStatement psCuerda = con.prepareStatement(sqlCuerda)) {

                    psCuerda.setInt(1, c.getCantidadCuerdas());
                    psCuerda.setBoolean(2, c.isEsElectrico());
                    psCuerda.setInt(3, c.getTipoMadera().getIdTipoMadera());

                    psCuerda.setString(4, c.getCodigo());

                    int filasCuerda = psCuerda.executeUpdate();
                    if (filasCuerda == 0) {
                        throw new PersistenciaException("No se pudo actualizar el instrumento de cuerda");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al actualizar el instrumento de cuerda", e);
                }

            } else if (i instanceof Percusion) {
                Percusion p = (Percusion) i;

                String sqlPercusion = "UPDATE percusion SET es_afinable = ?, fk_id_material_parche = ?, incluye_baquetas = ? WHERE fk_codigo = ?";

                try (PreparedStatement psPercusion = con.prepareStatement(sqlPercusion)) {

                    psPercusion.setBoolean(1, p.isEsAfinable());
                    psPercusion.setInt(2, p.getMaterialParche().getIdMaterialParche());
                    psPercusion.setBoolean(3, p.isIncluyeBaquetas());

                    psPercusion.setString(4, p.getCodigo());

                    int filasPercusion = psPercusion.executeUpdate();
                    if (filasPercusion == 0) {
                        throw new PersistenciaException("No se pudo actualizar el instrumento de percusion");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al actualizar el instrumento de percusion", e);
                }

            } else if (i instanceof Viento) {
                Viento v = (Viento) i;

                String sqlViento = "UPDATE viento SET fk_id_material_cuerpo = ?, fk_id_afinacion = ?, incluye_boquilla = ? WHERE fk_codigo = ?";

                try (PreparedStatement psViento = con.prepareStatement(sqlViento)) {

                    psViento.setInt(1, v.getMaterialCuerpo().getIdMaterialCuerpo());
                    psViento.setInt(2, v.getAfinacion().getIdAfinacion());
                    psViento.setBoolean(3, v.isIncluyeBoquilla());

                    psViento.setString(4, v.getCodigo());

                    int filasViento = psViento.executeUpdate();
                    if (filasViento == 0) {
                        throw new PersistenciaException("No se pudo actualizar el instrumento de viento");
                    }

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al actualizar el instrumento de viento", e);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Hubo un error al actualizar el instrumento.", e);
        }
    }

    @Override
    public void eliminar(Instrumento i) throws PersistenciaException {
        String sqlInstrumento = "DELETE FROM instrumento WHERE codigo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement psInstrumento = con.prepareStatement(sqlInstrumento)) {

            if (i instanceof Cuerda) {
                Cuerda c = (Cuerda) i;

                String sqlCuerda = "DELETE FROM cuerda WHERE fk_codigo = ?";

                try (PreparedStatement psCuerda = con.prepareStatement(sqlCuerda)) {

                    psCuerda.setString(1, c.getCodigo());

                    psCuerda.executeUpdate();

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al eliminar el instrumento de cuerda", e);
                }

            } else if (i instanceof Percusion) {
                Percusion p = (Percusion) i;

                String sqlPercusion = "DELETE FROM percusion WHERE fk_codigo = ?";

                try (PreparedStatement psPercusion = con.prepareStatement(sqlPercusion)) {

                    psPercusion.setString(1, p.getCodigo());

                    psPercusion.executeUpdate();

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al eliminar el instrumento de percusion", e);
                }

            } else if (i instanceof Viento) {
                Viento v = (Viento) i;

                String sqlViento = "DELETE FROM viento WHERE fk_codigo = ?";

                try (PreparedStatement psViento = con.prepareStatement(sqlViento)) {

                    psViento.setString(1, v.getCodigo());

                    psViento.executeUpdate();

                } catch (SQLException e) {
                    throw new PersistenciaException("Hubo un error al eliminar el instrumento de viento", e);
                }
            }

            psInstrumento.setString(1, i.getCodigo());

            psInstrumento.executeUpdate();

            // PENDIENTE LANZAR ERROR SI NO SE ENCONTRÓ LA FILAAAAAAAAAAAAA!!!!!!!!!!!!

        } catch (SQLException e) {
            throw new PersistenciaException("Hubo un error al eliminar el instrumento.", e);
        }
    }
}
