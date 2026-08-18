package com.inventariapp.materiales.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer y gestionar la conexión JDBC
 * con la base de datos MySQL (inventariapp_db) del proyecto InventariApp.
 *
 * Estándar de nombramiento aplicado:
 *  - Clase en PascalCase (ConexionBD).
 *  - Constantes en MAYÚSCULAS_CON_GUION_BAJO.
 *  - Métodos en camelCase, con verbo inicial (obtenerConexion, cerrarConexion).
 *
 * @author Luis Angel
 */
public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/inventariapp_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "Luis07120*";

    private static Connection conexion;

    // Constructor privado: clase de utilidad, no debe instanciarse.
    private ConexionBD() {
    }


    /**
     * Obtiene una conexión activa a la base de datos. Si no existe o
     * está cerrada, crea una nueva.
     *
     * @return objeto Connection listo para usar.
     * @throws SQLException si ocurre un error al conectar.
     */
    public static Connection obtenerConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            } catch (ClassNotFoundException e) {
                throw new SQLException("No se encontró el driver JDBC de MySQL.", e);
            }
        }
        return conexion;
    }

    /**
     * Cierra la conexión activa con la base de datos, si existe.
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
