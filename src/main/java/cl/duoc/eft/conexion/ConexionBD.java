package cl.duoc.eft.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexión hacia la base de datos MySQL clinica_vet_eft.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/clinica_vet_eft";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionBD() {
    }

    /**
     * Abre y devuelve una conexión activa a la base de datos.
     *
     * @return conexión JDBC abierta
     * @throws SQLException si falla la conexión con MySQL
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /**
     * Cierra la conexión si no es nula y sigue abierta.
     *
     * @param c conexión a cerrar
     */
    public static void closeConnection(Connection c) {
        if (c != null) {
            try {
                if (!c.isClosed()) {
                    c.close();
                }
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
}