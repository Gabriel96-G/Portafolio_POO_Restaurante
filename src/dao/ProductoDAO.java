
package dao;

import modelo.Producto;
import excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductoDAO {

    public void guardarProducto(Connection conexion, Producto producto)
            throws PersistenciaException {

        if (conexion == null || producto == null) {
            throw new PersistenciaException(
                    "Conexión o producto no válido."
            );
        }

        String sql = "INSERT INTO productos (codigo, nombre, precio) "
                + "VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nombre = ?, precio = ?";

        try (PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setInt(1, producto.getCodigo());
            sentencia.setString(2, producto.getNombre());
            sentencia.setDouble(3, producto.getPrecio());

            sentencia.setString(4, producto.getNombre());
            sentencia.setDouble(5, producto.getPrecio());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al guardar el producto.", e
            );
        }
    }
}
