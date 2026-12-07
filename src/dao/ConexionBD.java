
package dao;

import excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static Connection obtenerConexion()
            throws PersistenciaException {

        String url = "jdbc:mysql://localhost:3306/sabores_heredia";

        String usuario = System.getenv("DB_USER");
        String contrasena = System.getenv("DB_PASSWORD");

        if (usuario == null || contrasena == null) {
            throw new PersistenciaException(
                    "Faltan las credenciales de MySQL."
            );
        }

        try {
            return DriverManager.getConnection(
                    url, usuario, contrasena
            );

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error de conexión con MySQL.", e
            );
        }
    }
}
