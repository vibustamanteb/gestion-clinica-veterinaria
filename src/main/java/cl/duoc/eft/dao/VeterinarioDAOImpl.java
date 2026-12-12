package cl.duoc.eft.dao;

import cl.duoc.eft.conexion.ConexionBD;
import cl.duoc.eft.model.Veterinario;
import cl.duoc.eft.model.VeterinarioHonorarios;
import cl.duoc.eft.model.VeterinarioPlanta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación JDBC de {@link VeterinarioDAO} para operar sobre la tabla
 * {@code veterinario} y reconstruir instancias según el tipo de contrato.
 */
public class VeterinarioDAOImpl implements VeterinarioDAO {

    private static final int PLANTA = 1;
    private static final int HONORARIOS = 2;

    /**
     * Consulta todos los veterinarios ordenados por id y crea la subclase
     * correspondiente según {@code id_tipo}.
     *
     * @return lista de veterinarios registrados
     * @throws PersistenciaException si ocurre un error al consultar la base de datos
     */
    @Override
    public List<Veterinario> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT id, id_tipo, rut, nombre, tarifa_base, bono_urgencia, horas_operativo FROM veterinario ORDER BY id";
        List<Veterinario> out = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    int tipo = rs.getInt("id_tipo");
                    String rut = rs.getString("rut");
                    String nom = rs.getString("nombre");
                    double tarifa = rs.getDouble("tarifa_base");

                    Veterinario v;
                    if (tipo == PLANTA) {
                        v = new VeterinarioPlanta(rut, nom, tarifa, rs.getBoolean("bono_urgencia"));
                    } else {
                        v = new VeterinarioHonorarios(rut, nom, tarifa, rs.getInt("horas_operativo"));
                    }
                    v.setId(id);
                    out.add(v);
                }
            }
            return out;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al leer veterinarios.", e);
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }

    /**
     * Inserta un veterinario usando consulta parametrizada y asigna el id
     * generado por la base de datos al objeto recibido.
     *
     * @param v veterinario de planta u honorarios a registrar
     * @throws PersistenciaException si el tipo no es válido o falla la inserción
     */
    @Override
    public void insertar(Veterinario v) throws PersistenciaException {
        String sql = "INSERT INTO veterinario (id_tipo, rut, nombre, tarifa_base, bono_urgencia, horas_operativo) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                if (v instanceof VeterinarioPlanta p) {
                    ps.setInt(1, PLANTA);
                    ps.setString(2, p.getRut());
                    ps.setString(3, p.getNombre());
                    ps.setDouble(4, p.getTarifaBase());
                    ps.setBoolean(5, p.isBonoUrgencia());
                    ps.setNull(6, Types.INTEGER);
                } else if (v instanceof VeterinarioHonorarios h) {
                    ps.setInt(1, HONORARIOS);
                    ps.setString(2, h.getRut());
                    ps.setString(3, h.getNombre());
                    ps.setDouble(4, h.getTarifaBase());
                    ps.setNull(5, Types.BOOLEAN);
                    ps.setInt(6, h.getHorasOperativo());
                } else {
                    throw new PersistenciaException("Tipo no valido.");
                }

                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new PersistenciaException("No se inserto el registro.");
                }

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        v.setId(keys.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar veterinario.", e);
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }

    /**
     * Actualiza los campos de un veterinario existente según su id.
     *
     * @param v veterinario con los datos actualizados y su id vigente
     * @throws PersistenciaException si el tipo no es válido, no existe el id o falla la consulta
     */
    @Override
    public void actualizar(Veterinario v) throws PersistenciaException {
        String sql = "UPDATE veterinario SET id_tipo = ?, rut = ?, nombre = ?, tarifa_base = ?, bono_urgencia = ?, horas_operativo = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (v instanceof VeterinarioPlanta p) {
                    ps.setInt(1, PLANTA);
                    ps.setString(2, p.getRut());
                    ps.setString(3, p.getNombre());
                    ps.setDouble(4, p.getTarifaBase());
                    ps.setBoolean(5, p.isBonoUrgencia());
                    ps.setNull(6, Types.INTEGER);
                } else if (v instanceof VeterinarioHonorarios h) {
                    ps.setInt(1, HONORARIOS);
                    ps.setString(2, h.getRut());
                    ps.setString(3, h.getNombre());
                    ps.setDouble(4, h.getTarifaBase());
                    ps.setNull(5, Types.BOOLEAN);
                    ps.setInt(6, h.getHorasOperativo());
                } else {
                    throw new PersistenciaException("Tipo no valido.");
                }
                ps.setInt(7, v.getId());

                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new PersistenciaException("No se encontro el registro.");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar veterinario.", e);
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }

    /**
     * Elimina un veterinario de la base de datos según su identificador.
     *
     * @param id identificador del registro a eliminar
     * @throws PersistenciaException si no se encuentra el registro o falla la eliminación
     */
    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM veterinario WHERE id = ?";
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new PersistenciaException("No se encontro el registro.");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar veterinario.", e);
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }
}